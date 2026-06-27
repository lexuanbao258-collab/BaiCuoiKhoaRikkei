package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.AssessmentRoundRequest;
import ra.demo.model.dto.response.AssessmentRoundResponse;
import ra.demo.model.entity.AssessmentRound;
import ra.demo.model.entity.InternshipPhase;
import ra.demo.repository.AssessmentRoundRepository;
import ra.demo.repository.InternshipPhaseRepository;
import ra.demo.service.AssessmentRoundService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AssessmentRoundServiceImpl implements AssessmentRoundService {
    private final AssessmentRoundRepository roundRepository;
    private final InternshipPhaseRepository phaseRepository;

    @Override
    public List<AssessmentRoundResponse> getRounds(Long phaseId) {
        List<AssessmentRound> rounds = phaseId == null
                ? roundRepository.findAll()
                : roundRepository.findByPhasePhaseId(phaseId);
        return rounds.stream().map(this::mapToResponse).toList();
    }

    @Override
    public AssessmentRoundResponse getRoundById(Long roundId) {
        return mapToResponse(findRoundById(roundId));
    }

    @Override
    public AssessmentRoundResponse insertRound(AssessmentRoundRequest request) {
        validateDateRange(request);
        InternshipPhase phase = findPhaseById(request.getPhaseId());

        AssessmentRound round = AssessmentRound.builder()
                .phase(phase)
                .roundName(request.getRoundName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .description(request.getDescription())
                .isActive(request.getIsActive() == null ? true : request.getIsActive())
                .build();

        return mapToResponse(roundRepository.save(round));
    }

    @Override
    public AssessmentRoundResponse updateRound(Long roundId, AssessmentRoundRequest request) {
        validateDateRange(request);
        AssessmentRound round = findRoundById(roundId);
        InternshipPhase phase = findPhaseById(request.getPhaseId());

        round.setPhase(phase);
        round.setRoundName(request.getRoundName());
        round.setStartDate(request.getStartDate());
        round.setEndDate(request.getEndDate());
        round.setDescription(request.getDescription());
        round.setIsActive(request.getIsActive() == null ? true : request.getIsActive());

        return mapToResponse(roundRepository.save(round));
    }

    @Override
    public AssessmentRoundResponse deleteRound(Long roundId) {
        AssessmentRound round = findRoundById(roundId);
        roundRepository.delete(round);
        return mapToResponse(round);
    }

    private AssessmentRound findRoundById(Long roundId) {
        return roundRepository.findById(roundId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đợt đánh giá có id = " + roundId));
    }

    private InternshipPhase findPhaseById(Long phaseId) {
        return phaseRepository.findById(phaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập có id = " + phaseId));
    }

    private void validateDateRange(AssessmentRoundRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidRequestException("Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu");
        }
    }

    private AssessmentRoundResponse mapToResponse(AssessmentRound round) {
        return AssessmentRoundResponse.builder()
                .roundId(round.getRoundId())
                .phaseId(round.getPhase().getPhaseId())
                .phaseName(round.getPhase().getPhaseName())
                .roundName(round.getRoundName())
                .startDate(round.getStartDate())
                .endDate(round.getEndDate())
                .description(round.getDescription())
                .isActive(round.getIsActive())
                .createdAt(round.getCreatedAt())
                .updatedAt(round.getUpdatedAt())
                .build();
    }
}
