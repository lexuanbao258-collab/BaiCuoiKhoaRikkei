package ra.demo.service;

import ra.demo.model.dto.request.AssessmentRoundRequest;
import ra.demo.model.dto.response.AssessmentRoundResponse;

import java.util.List;

public interface AssessmentRoundService {
    List<AssessmentRoundResponse> getRounds(Long phaseId);

    AssessmentRoundResponse getRoundById(Long roundId);

    AssessmentRoundResponse insertRound(AssessmentRoundRequest request);

    AssessmentRoundResponse updateRound(Long roundId, AssessmentRoundRequest request);

    AssessmentRoundResponse deleteRound(Long roundId);
}
