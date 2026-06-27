package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.AssessmentResult;

import java.util.List;

@Repository
public interface AssessmentResultRepository extends JpaRepository<AssessmentResult, Long> {
    List<AssessmentResult> findByAssignmentAssignmentId(Long assignmentId);

    List<AssessmentResult> findByAssignmentStudentStudentId(Long studentId);

    List<AssessmentResult> findByAssignmentMentorMentorId(Long mentorId);

    boolean existsByAssignmentAssignmentIdAndRoundRoundIdAndCriterionCriterionId(Long assignmentId, Long roundId, Long criterionId);

    boolean existsByAssignmentAssignmentIdAndRoundRoundIdAndCriterionCriterionIdAndResultIdNot(Long assignmentId, Long roundId, Long criterionId, Long resultId);
}
