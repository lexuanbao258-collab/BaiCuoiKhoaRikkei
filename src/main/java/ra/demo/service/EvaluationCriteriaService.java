package ra.demo.service;

import ra.demo.model.dto.request.EvaluationCriteriaRequest;
import ra.demo.model.dto.response.EvaluationCriteriaResponse;

import java.util.List;

public interface EvaluationCriteriaService {
    List<EvaluationCriteriaResponse> getCriteria();

    EvaluationCriteriaResponse getCriterionById(Long criterionId);

    EvaluationCriteriaResponse insertCriterion(EvaluationCriteriaRequest request);

    EvaluationCriteriaResponse updateCriterion(Long criterionId, EvaluationCriteriaRequest request);

    EvaluationCriteriaResponse deleteCriterion(Long criterionId);
}
