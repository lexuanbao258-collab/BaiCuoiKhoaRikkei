package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.common.RoleName;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.AssessmentResultRequest;
import ra.demo.model.dto.request.AssessmentResultUpdateRequest;
import ra.demo.model.dto.response.AssessmentResultResponse;
import ra.demo.model.entity.AssessmentResult;
import ra.demo.model.entity.AssessmentRound;
import ra.demo.model.entity.EvaluationCriteria;
import ra.demo.model.entity.InternshipAssignment;
import ra.demo.model.entity.Users;
import ra.demo.repository.AssessmentResultRepository;
import ra.demo.repository.AssessmentRoundRepository;
import ra.demo.repository.EvaluationCriteriaRepository;
import ra.demo.repository.InternshipAssignmentRepository;
import ra.demo.repository.RoundCriteriaRepository;
import ra.demo.security.util.CurrentUserProvider;
import ra.demo.service.AssessmentResultService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AssessmentResultServiceImpl implements AssessmentResultService {
    private final AssessmentResultRepository resultRepository;
    private final InternshipAssignmentRepository assignmentRepository;
    private final AssessmentRoundRepository roundRepository;
    private final EvaluationCriteriaRepository criteriaRepository;
    private final RoundCriteriaRepository roundCriteriaRepository;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public List<AssessmentResultResponse> getResults(Long assignmentId) {
        Users currentUser = currentUserProvider.getCurrentUser();

        List<AssessmentResult> results;
        if (assignmentId != null) {
            results = resultRepository.findByAssignmentAssignmentId(assignmentId);
        } else if (currentUser.getRole() == RoleName.ADMIN) {
            results = resultRepository.findAll();
        } else if (currentUser.getRole() == RoleName.MENTOR) {
            results = resultRepository.findByAssignmentMentorMentorId(currentUser.getUserId());
        } else {
            results = resultRepository.findByAssignmentStudentStudentId(currentUser.getUserId());
        }

        return results.stream()
                .filter(result -> canReadResult(currentUser, result))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AssessmentResultResponse insertResult(AssessmentResultRequest request) {
        Users currentUser = currentUserProvider.getCurrentUser();

        if (currentUser.getRole() != RoleName.MENTOR) {
            throw new AccessDeniedException("Chỉ mentor mới được tạo kết quả đánh giá");
        }

        InternshipAssignment assignment = findAssignmentById(request.getAssignmentId());
        AssessmentRound round = findRoundById(request.getRoundId());
        EvaluationCriteria criterion = findCriterionById(request.getCriterionId());

        validateMentorCanEvaluate(currentUser, assignment);
        validateResultRelation(assignment, round, criterion, request.getScore());

        if (resultRepository.existsByAssignmentAssignmentIdAndRoundRoundIdAndCriterionCriterionId(
                request.getAssignmentId(), request.getRoundId(), request.getCriterionId())) {
            throw new DuplicateResourceException("Kết quả đánh giá cho phân công, đợt và tiêu chí này đã tồn tại");
        }

        AssessmentResult result = AssessmentResult.builder()
                .assignment(assignment)
                .round(round)
                .criterion(criterion)
                .score(request.getScore())
                .comments(request.getComments())
                .evaluatedBy(currentUser)
                .evaluationDate(LocalDateTime.now())
                .build();

        return mapToResponse(resultRepository.save(result));
    }

    @Override
    public AssessmentResultResponse updateResult(Long resultId, AssessmentResultUpdateRequest request) {
        Users currentUser = currentUserProvider.getCurrentUser();

        if (currentUser.getRole() != RoleName.MENTOR) {
            throw new AccessDeniedException("Chỉ mentor mới được cập nhật kết quả đánh giá");
        }

        AssessmentResult result = findResultById(resultId);
        validateMentorCanEvaluate(currentUser, result.getAssignment());

        if (!result.getEvaluatedBy().getUserId().equals(currentUser.getUserId())) {
            throw new AccessDeniedException("Mentor chỉ được cập nhật kết quả do chính mình tạo");
        }

        validateScore(request.getScore(), result.getCriterion().getMaxScore());

        result.setScore(request.getScore());
        result.setComments(request.getComments());
        result.setEvaluationDate(LocalDateTime.now());

        return mapToResponse(resultRepository.save(result));
    }

    private boolean canReadResult(Users currentUser, AssessmentResult result) {
        if (currentUser.getRole() == RoleName.ADMIN) {
            return true;
        }
        if (currentUser.getRole() == RoleName.MENTOR) {
            return result.getAssignment().getMentor().getMentorId().equals(currentUser.getUserId());
        }
        return result.getAssignment().getStudent().getStudentId().equals(currentUser.getUserId());
    }

    private void validateMentorCanEvaluate(Users currentUser, InternshipAssignment assignment) {
        if (!assignment.getMentor().getMentorId().equals(currentUser.getUserId())) {
            throw new AccessDeniedException("Mentor chỉ được đánh giá sinh viên được phân công cho mình");
        }
    }

    private void validateResultRelation(InternshipAssignment assignment, AssessmentRound round, EvaluationCriteria criterion, BigDecimal score) {
        if (!assignment.getPhase().getPhaseId().equals(round.getPhase().getPhaseId())) {
            throw new InvalidRequestException("Đợt đánh giá không thuộc giai đoạn thực tập của phân công này");
        }

        if (!roundCriteriaRepository.existsByRoundRoundIdAndCriterionCriterionId(round.getRoundId(), criterion.getCriterionId())) {
            throw new InvalidRequestException("Tiêu chí này chưa được thêm vào đợt đánh giá");
        }

        validateScore(score, criterion.getMaxScore());
    }

    private void validateScore(BigDecimal score, BigDecimal maxScore) {
        if (score.compareTo(maxScore) > 0) {
            throw new InvalidRequestException("Điểm đánh giá không được vượt quá điểm tối đa của tiêu chí");
        }
    }

    private InternshipAssignment findAssignmentById(Long assignmentId) {
        return assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phân công thực tập có id = " + assignmentId));
    }

    private AssessmentRound findRoundById(Long roundId) {
        return roundRepository.findById(roundId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đợt đánh giá có id = " + roundId));
    }

    private EvaluationCriteria findCriterionById(Long criterionId) {
        return criteriaRepository.findById(criterionId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tiêu chí đánh giá có id = " + criterionId));
    }

    private AssessmentResult findResultById(Long resultId) {
        return resultRepository.findById(resultId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy kết quả đánh giá có id = " + resultId));
    }

    private AssessmentResultResponse mapToResponse(AssessmentResult result) {
        InternshipAssignment assignment = result.getAssignment();
        return AssessmentResultResponse.builder()
                .resultId(result.getResultId())
                .assignmentId(assignment.getAssignmentId())
                .studentId(assignment.getStudent().getStudentId())
                .studentName(assignment.getStudent().getUser().getFullName())
                .mentorId(assignment.getMentor().getMentorId())
                .mentorName(assignment.getMentor().getUser().getFullName())
                .roundId(result.getRound().getRoundId())
                .roundName(result.getRound().getRoundName())
                .criterionId(result.getCriterion().getCriterionId())
                .criterionName(result.getCriterion().getCriterionName())
                .maxScore(result.getCriterion().getMaxScore())
                .score(result.getScore())
                .comments(result.getComments())
                .evaluatedById(result.getEvaluatedBy().getUserId())
                .evaluatedByName(result.getEvaluatedBy().getFullName())
                .evaluationDate(result.getEvaluationDate())
                .createdAt(result.getCreatedAt())
                .updatedAt(result.getUpdatedAt())
                .build();
    }
}
