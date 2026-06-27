package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.common.AssignmentStatus;
import ra.demo.common.RoleName;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.AssignmentStatusRequest;
import ra.demo.model.dto.request.InternshipAssignmentRequest;
import ra.demo.model.dto.response.InternshipAssignmentResponse;
import ra.demo.model.entity.InternshipAssignment;
import ra.demo.model.entity.InternshipPhase;
import ra.demo.model.entity.Mentor;
import ra.demo.model.entity.Student;
import ra.demo.model.entity.Users;
import ra.demo.repository.InternshipAssignmentRepository;
import ra.demo.repository.InternshipPhaseRepository;
import ra.demo.repository.MentorRepository;
import ra.demo.repository.StudentRepository;
import ra.demo.security.util.CurrentUserProvider;
import ra.demo.service.InternshipAssignmentService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InternshipAssignmentServiceImpl implements InternshipAssignmentService {
    private final InternshipAssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;
    private final MentorRepository mentorRepository;
    private final InternshipPhaseRepository phaseRepository;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public List<InternshipAssignmentResponse> getAssignments(Long studentId, Long mentorId, Long phaseId) {
        Users currentUser = currentUserProvider.getCurrentUser();

        List<InternshipAssignment> assignments;
        if (currentUser.getRole() == RoleName.ADMIN) {
            assignments = assignmentRepository.findAll();
        } else if (currentUser.getRole() == RoleName.MENTOR) {
            assignments = assignmentRepository.findByMentorMentorId(currentUser.getUserId());
        } else {
            assignments = assignmentRepository.findByStudentStudentId(currentUser.getUserId());
        }

        return assignments.stream()
                .filter(a -> studentId == null || a.getStudent().getStudentId().equals(studentId))
                .filter(a -> mentorId == null || a.getMentor().getMentorId().equals(mentorId))
                .filter(a -> phaseId == null || a.getPhase().getPhaseId().equals(phaseId))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InternshipAssignmentResponse getAssignmentById(Long assignmentId) {
        Users currentUser = currentUserProvider.getCurrentUser();
        InternshipAssignment assignment = findAssignmentById(assignmentId);
        checkAssignmentReadable(currentUser, assignment);
        return mapToResponse(assignment);
    }

    @Override
    public InternshipAssignmentResponse insertAssignment(InternshipAssignmentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên có id = " + request.getStudentId()));
        Mentor mentor = mentorRepository.findById(request.getMentorId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mentor có id = " + request.getMentorId()));
        InternshipPhase phase = phaseRepository.findById(request.getPhaseId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập có id = " + request.getPhaseId()));

        if (assignmentRepository.existsByStudentStudentIdAndPhasePhaseId(request.getStudentId(), request.getPhaseId())) {
            throw new DuplicateResourceException("Sinh viên đã được phân công trong giai đoạn thực tập này");
        }

        InternshipAssignment assignment = InternshipAssignment.builder()
                .student(student)
                .mentor(mentor)
                .phase(phase)
                .status(request.getStatus() == null ? AssignmentStatus.PENDING : request.getStatus())
                .build();

        return mapToResponse(assignmentRepository.save(assignment));
    }

    @Override
    public InternshipAssignmentResponse updateAssignmentStatus(Long assignmentId, AssignmentStatusRequest request) {
        InternshipAssignment assignment = findAssignmentById(assignmentId);
        assignment.setStatus(request.getStatus());
        return mapToResponse(assignmentRepository.save(assignment));
    }

    private InternshipAssignment findAssignmentById(Long assignmentId) {
        return assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phân công thực tập có id = " + assignmentId));
    }

    private void checkAssignmentReadable(Users currentUser, InternshipAssignment assignment) {
        if (currentUser.getRole() == RoleName.ADMIN) {
            return;
        }
        if (currentUser.getRole() == RoleName.MENTOR
                && assignment.getMentor().getMentorId().equals(currentUser.getUserId())) {
            return;
        }
        if (currentUser.getRole() == RoleName.STUDENT
                && assignment.getStudent().getStudentId().equals(currentUser.getUserId())) {
            return;
        }
        throw new AccessDeniedException("Bạn không có quyền xem phân công thực tập này");
    }

    private InternshipAssignmentResponse mapToResponse(InternshipAssignment assignment) {
        return InternshipAssignmentResponse.builder()
                .assignmentId(assignment.getAssignmentId())
                .studentId(assignment.getStudent().getStudentId())
                .studentCode(assignment.getStudent().getStudentCode())
                .studentName(assignment.getStudent().getUser().getFullName())
                .mentorId(assignment.getMentor().getMentorId())
                .mentorName(assignment.getMentor().getUser().getFullName())
                .phaseId(assignment.getPhase().getPhaseId())
                .phaseName(assignment.getPhase().getPhaseName())
                .assignedDate(assignment.getAssignedDate())
                .status(assignment.getStatus())
                .createdAt(assignment.getCreatedAt())
                .updatedAt(assignment.getUpdatedAt())
                .build();
    }
}
