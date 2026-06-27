package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.RoundCriteriaRequest;
import ra.demo.model.dto.request.RoundCriteriaUpdateRequest;
import ra.demo.model.dto.response.RoundCriteriaResponse;
import ra.demo.model.entity.AssessmentRound;
import ra.demo.model.entity.EvaluationCriteria;
import ra.demo.model.entity.RoundCriteria;
import ra.demo.repository.AssessmentRoundRepository;
import ra.demo.repository.EvaluationCriteriaRepository;
import ra.demo.repository.RoundCriteriaRepository;
import ra.demo.service.RoundCriteriaService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RoundCriteriaServiceImpl implements RoundCriteriaService {
    private final RoundCriteriaRepository roundCriteriaRepository;
    private final AssessmentRoundRepository roundRepository;
    private final EvaluationCriteriaRepository criteriaRepository;

    @Override
    public List<RoundCriteriaResponse> getRoundCriteria(Long roundId) {
        List<RoundCriteria> data = roundId == null
                ? roundCriteriaRepository.findAll()
                : roundCriteriaRepository.findByRoundRoundId(roundId);
        return data.stream().map(this::mapToResponse).toList();
    }

    @Override
    public RoundCriteriaResponse getRoundCriterionById(Long roundCriterionId) {
        return mapToResponse(findRoundCriterionById(roundCriterionId));
    }

    @Override
    public RoundCriteriaResponse insertRoundCriterion(RoundCriteriaRequest request) {
        AssessmentRound round = findRoundById(request.getRoundId());
        EvaluationCriteria criterion = findCriterionById(request.getCriterionId());

        if (roundCriteriaRepository.existsByRoundRoundIdAndCriterionCriterionId(request.getRoundId(), request.getCriterionId())) {
            throw new DuplicateResourceException("Tiêu chí này đã tồn tại trong đợt đánh giá");
        }

        RoundCriteria roundCriteria = RoundCriteria.builder()
                .round(round)
                .criterion(criterion)
                .weight(request.getWeight())
                .build();

        return mapToResponse(roundCriteriaRepository.save(roundCriteria));
    }

    @Override
    public RoundCriteriaResponse updateRoundCriterion(Long roundCriterionId, RoundCriteriaUpdateRequest request) {
        RoundCriteria roundCriteria = findRoundCriterionById(roundCriterionId);
        roundCriteria.setWeight(request.getWeight());
        return mapToResponse(roundCriteriaRepository.save(roundCriteria));
    }

    @Override
    public RoundCriteriaResponse deleteRoundCriterion(Long roundCriterionId) {
        RoundCriteria roundCriteria = findRoundCriterionById(roundCriterionId);
        roundCriteriaRepository.delete(roundCriteria);
        return mapToResponse(roundCriteria);
    }

    private RoundCriteria findRoundCriterionById(Long roundCriterionId) {
        return roundCriteriaRepository.findById(roundCriterionId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tiêu chí trong đợt đánh giá có id = " + roundCriterionId));
    }

    private AssessmentRound findRoundById(Long roundId) {
        return roundRepository.findById(roundId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đợt đánh giá có id = " + roundId));
    }

    private EvaluationCriteria findCriterionById(Long criterionId) {
        return criteriaRepository.findById(criterionId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tiêu chí đánh giá có id = " + criterionId));
    }

    private RoundCriteriaResponse mapToResponse(RoundCriteria roundCriteria) {
        return RoundCriteriaResponse.builder()
                .roundCriterionId(roundCriteria.getRoundCriterionId())
                .roundId(roundCriteria.getRound().getRoundId())
                .roundName(roundCriteria.getRound().getRoundName())
                .criterionId(roundCriteria.getCriterion().getCriterionId())
                .criterionName(roundCriteria.getCriterion().getCriterionName())
                .maxScore(roundCriteria.getCriterion().getMaxScore())
                .weight(roundCriteria.getWeight())
                .createdAt(roundCriteria.getCreatedAt())
                .updatedAt(roundCriteria.getUpdatedAt())
                .build();
    }
}
