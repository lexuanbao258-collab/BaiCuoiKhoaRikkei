package ra.demo.service;

import ra.demo.model.dto.request.InternshipPhaseRequest;
import ra.demo.model.dto.response.InternshipPhaseResponse;

import java.util.List;

public interface InternshipPhaseService {
    List<InternshipPhaseResponse> getPhases();

    InternshipPhaseResponse getPhaseById(Long phaseId);

    InternshipPhaseResponse insertPhase(InternshipPhaseRequest request);

    InternshipPhaseResponse updatePhase(Long phaseId, InternshipPhaseRequest request);

    InternshipPhaseResponse deletePhase(Long phaseId);
}
