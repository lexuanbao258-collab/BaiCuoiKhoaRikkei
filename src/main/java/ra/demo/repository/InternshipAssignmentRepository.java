package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.InternshipAssignment;

import java.util.List;

@Repository
public interface InternshipAssignmentRepository extends JpaRepository<InternshipAssignment, Long> {
    List<InternshipAssignment> findByStudentStudentId(Long studentId);

    List<InternshipAssignment> findByMentorMentorId(Long mentorId);

    List<InternshipAssignment> findByPhasePhaseId(Long phaseId);

    List<InternshipAssignment> findByMentorMentorIdAndStudentStudentId(Long mentorId, Long studentId);

    boolean existsByStudentStudentIdAndPhasePhaseId(Long studentId, Long phaseId);

    boolean existsByMentorMentorIdAndStudentStudentId(Long mentorId, Long studentId);
}
