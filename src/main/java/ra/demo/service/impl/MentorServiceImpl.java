package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.common.RoleName;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.MentorRequest;
import ra.demo.model.dto.request.MentorUpdateRequest;
import ra.demo.model.dto.response.MentorResponse;
import ra.demo.model.entity.Mentor;
import ra.demo.model.entity.Users;
import ra.demo.repository.MentorRepository;
import ra.demo.repository.UserRepository;
import ra.demo.security.util.CurrentUserProvider;
import ra.demo.service.MentorService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MentorServiceImpl implements MentorService {
    private final MentorRepository mentorRepository;
    private final UserRepository userRepository;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public List<MentorResponse> getMentors() {
        return mentorRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public MentorResponse getMentorById(Long mentorId) {
        Users currentUser = currentUserProvider.getCurrentUser();
        Mentor mentor = findMentorById(mentorId);

        if (currentUser.getRole() == RoleName.MENTOR && !currentUser.getUserId().equals(mentorId)) {
            throw new AccessDeniedException("Mentor chỉ được xem hồ sơ của chính mình");
        }

        return mapToResponse(mentor);
    }

    @Override
    public MentorResponse insertMentor(MentorRequest mentorRequest) {
        Users user = userRepository.findById(mentorRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng có id = " + mentorRequest.getUserId()));

        if (user.getRole() != RoleName.MENTOR) {
            throw new InvalidRequestException("Chỉ được tạo hồ sơ mentor cho user có role MENTOR");
        }

        if (mentorRepository.existsById(mentorRequest.getUserId())) {
            throw new DuplicateResourceException("User này đã có hồ sơ mentor");
        }

        Mentor mentor = Mentor.builder()
                .user(user)
                .department(mentorRequest.getDepartment())
                .academicRank(mentorRequest.getAcademicRank())
                .build();

        return mapToResponse(mentorRepository.save(mentor));
    }

    @Override
    public MentorResponse updateMentor(Long mentorId, MentorUpdateRequest mentorUpdateRequest) {
        Users currentUser = currentUserProvider.getCurrentUser();
        Mentor mentor = findMentorById(mentorId);

        if (currentUser.getRole() == RoleName.MENTOR && !currentUser.getUserId().equals(mentorId)) {
            throw new AccessDeniedException("Mentor chỉ được cập nhật hồ sơ của chính mình");
        }

        mentor.setDepartment(mentorUpdateRequest.getDepartment());
        mentor.setAcademicRank(mentorUpdateRequest.getAcademicRank());

        return mapToResponse(mentorRepository.save(mentor));
    }

    private Mentor findMentorById(Long mentorId) {
        return mentorRepository.findById(mentorId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mentor có id = " + mentorId));
    }

    private MentorResponse mapToResponse(Mentor mentor) {
        Users user = mentor.getUser();
        return MentorResponse.builder()
                .mentorId(mentor.getMentorId())
                .userId(user.getUserId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .department(mentor.getDepartment())
                .academicRank(mentor.getAcademicRank())
                .createdAt(mentor.getCreatedAt())
                .updatedAt(mentor.getUpdatedAt())
                .build();
    }
}
