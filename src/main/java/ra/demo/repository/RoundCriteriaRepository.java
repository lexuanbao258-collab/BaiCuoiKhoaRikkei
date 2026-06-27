package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.RoundCriteria;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoundCriteriaRepository extends JpaRepository<RoundCriteria, Long> {
    List<RoundCriteria> findByRoundRoundId(Long roundId);

    boolean existsByRoundRoundIdAndCriterionCriterionId(Long roundId, Long criterionId);

    boolean existsByRoundRoundIdAndCriterionCriterionIdAndRoundCriterionIdNot(Long roundId, Long criterionId, Long roundCriterionId);

    Optional<RoundCriteria> findByRoundRoundIdAndCriterionCriterionId(Long roundId, Long criterionId);
}
