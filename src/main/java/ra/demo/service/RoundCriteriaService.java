package ra.demo.service;

import ra.demo.model.dto.request.RoundCriteriaRequest;
import ra.demo.model.dto.request.RoundCriteriaUpdateRequest;
import ra.demo.model.dto.response.RoundCriteriaResponse;

import java.util.List;

public interface RoundCriteriaService {
    List<RoundCriteriaResponse> getRoundCriteria(Long roundId);

    RoundCriteriaResponse getRoundCriterionById(Long roundCriterionId);

    RoundCriteriaResponse insertRoundCriterion(RoundCriteriaRequest request);

    RoundCriteriaResponse updateRoundCriterion(Long roundCriterionId, RoundCriteriaUpdateRequest request);

    RoundCriteriaResponse deleteRoundCriterion(Long roundCriterionId);
}
