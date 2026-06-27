package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.EvaluationCriteria;

@Repository
public interface EvaluationCriteriaRepository extends JpaRepository<EvaluationCriteria, Long> {
    boolean existsByCriterionName(String criterionName);

    boolean existsByCriterionNameAndCriterionIdNot(String criterionName, Long criterionId);
}
