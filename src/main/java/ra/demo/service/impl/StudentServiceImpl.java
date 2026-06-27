package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.common.RoleName;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.StudentRequest;
import ra.demo.model.dto.request.StudentUpdateRequest;
import ra.demo.model.dto.response.StudentResponse;
import ra.demo.model.entity.InternshipAssignment;
import ra.demo.model.entity.Student;
import ra.demo.model.entity.Users;
import ra.demo.repository.InternshipAssignmentRepository;
import ra.demo.repository.StudentRepository;
import ra.demo.repository.UserRepository;
import ra.demo.security.util.CurrentUserProvider;
import ra.demo.service.StudentService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final InternshipAssignmentRepository assignmentRepository;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public List<StudentResponse> getStudents() {
        Users currentUser = currentUserProvider.getCurrentUser();

        if (currentUser.getRole() == RoleName.ADMIN) {
            return studentRepository.findAll().stream()
                    .map(this::mapToResponse)
                    .toList();
        }

        if (currentUser.getRole() == RoleName.MENTOR) {
            Map<Long, Student> students = new LinkedHashMap<>();
            for (InternshipAssignment assignment : assignmentRepository.findByMentorMentorId(currentUser.getUserId())) {
                students.put(assignment.getStudent().getStudentId(), assignment.getStudent());
            }
            return students.values().stream().map(this::mapToResponse).toList();
        }

        throw new AccessDeniedException("Bạn không có quyền lấy danh sách sinh viên");
    }

    @Override
    public StudentResponse getStudentById(Long studentId) {
        Users currentUser = currentUserProvider.getCurrentUser();
        Student student = findStudentById(studentId);
        checkStudentReadable(currentUser, studentId);
        return mapToResponse(student);
    }

    @Override
    public StudentResponse insertStudent(StudentRequest studentRequest) {
        Users user = userRepository.findById(studentRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng có id = " + studentRequest.getUserId()));

        if (user.getRole() != RoleName.STUDENT) {
            throw new InvalidRequestException("Chỉ được tạo hồ sơ sinh viên cho user có role STUDENT");
        }

        if (studentRepository.existsById(studentRequest.getUserId())) {
            throw new DuplicateResourceException("User này đã có hồ sơ sinh viên");
        }

        if (studentRepository.existsByStudentCode(studentRequest.getStudentCode())) {
            throw new DuplicateResourceException("Mã sinh viên đã tồn tại");
        }

        Student student = Student.builder()
                .user(user)
                .studentCode(studentRequest.getStudentCode())
                .major(studentRequest.getMajor())
                .className(studentRequest.getClassName())
                .dateOfBirth(studentRequest.getDateOfBirth())
                .address(studentRequest.getAddress())
                .build();

        return mapToResponse(studentRepository.save(student));
    }

    @Override
    public StudentResponse updateStudent(Long studentId, StudentUpdateRequest studentUpdateRequest) {
        Users currentUser = currentUserProvider.getCurrentUser();
        checkStudentWritable(currentUser, studentId);

        Student student = findStudentById(studentId);

        if (studentRepository.existsByStudentCodeAndStudentIdNot(studentUpdateRequest.getStudentCode(), studentId)) {
            throw new DuplicateResourceException("Mã sinh viên đã tồn tại");
        }

        student.setStudentCode(studentUpdateRequest.getStudentCode());
        student.setMajor(studentUpdateRequest.getMajor());
        student.setClassName(studentUpdateRequest.getClassName());
        student.setDateOfBirth(studentUpdateRequest.getDateOfBirth());
        student.setAddress(studentUpdateRequest.getAddress());

        return mapToResponse(studentRepository.save(student));
    }

    private Student findStudentById(Long studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên có id = " + studentId));
    }

    private void checkStudentReadable(Users currentUser, Long studentId) {
        if (currentUser.getRole() == RoleName.ADMIN) {
            return;
        }
        if (currentUser.getRole() == RoleName.STUDENT && currentUser.getUserId().equals(studentId)) {
            return;
        }
        if (currentUser.getRole() == RoleName.MENTOR
                && assignmentRepository.existsByMentorMentorIdAndStudentStudentId(currentUser.getUserId(), studentId)) {
            return;
        }
        throw new AccessDeniedException("Bạn không có quyền xem hồ sơ sinh viên này");
    }

    private void checkStudentWritable(Users currentUser, Long studentId) {
        if (currentUser.getRole() == RoleName.ADMIN) {
            return;
        }
        if (currentUser.getRole() == RoleName.STUDENT && currentUser.getUserId().equals(studentId)) {
            return;
        }
        throw new AccessDeniedException("Bạn không có quyền cập nhật hồ sơ sinh viên này");
    }

    private StudentResponse mapToResponse(Student student) {
        Users user = student.getUser();
        return StudentResponse.builder()
                .studentId(student.getStudentId())
                .userId(user.getUserId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .studentCode(student.getStudentCode())
                .major(student.getMajor())
                .className(student.getClassName())
                .dateOfBirth(student.getDateOfBirth())
                .address(student.getAddress())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }
}
