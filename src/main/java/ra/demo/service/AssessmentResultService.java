package ra.demo.service;

import ra.demo.model.dto.request.AssessmentResultRequest;
import ra.demo.model.dto.request.AssessmentResultUpdateRequest;
import ra.demo.model.dto.response.AssessmentResultResponse;

import java.util.List;

public interface AssessmentResultService {
    List<AssessmentResultResponse> getResults(Long assignmentId);

    AssessmentResultResponse insertResult(AssessmentResultRequest request);

    AssessmentResultResponse updateResult(Long resultId, AssessmentResultUpdateRequest request);
}
