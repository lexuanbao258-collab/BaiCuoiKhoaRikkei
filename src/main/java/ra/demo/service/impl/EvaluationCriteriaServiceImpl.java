package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.EvaluationCriteriaRequest;
import ra.demo.model.dto.response.EvaluationCriteriaResponse;
import ra.demo.model.entity.EvaluationCriteria;
import ra.demo.repository.EvaluationCriteriaRepository;
import ra.demo.service.EvaluationCriteriaService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EvaluationCriteriaServiceImpl implements EvaluationCriteriaService {
    private final EvaluationCriteriaRepository criteriaRepository;

    @Override
    public List<EvaluationCriteriaResponse> getCriteria() {
        return criteriaRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public EvaluationCriteriaResponse getCriterionById(Long criterionId) {
        return mapToResponse(findCriterionById(criterionId));
    }

    @Override
    public EvaluationCriteriaResponse insertCriterion(EvaluationCriteriaRequest request) {
        if (criteriaRepository.existsByCriterionName(request.getCriterionName())) {
            throw new DuplicateResourceException("Tên tiêu chí đánh giá đã tồn tại");
        }

        EvaluationCriteria criteria = EvaluationCriteria.builder()
                .criterionName(request.getCriterionName())
                .description(request.getDescription())
                .maxScore(request.getMaxScore())
                .build();

        return mapToResponse(criteriaRepository.save(criteria));
    }

    @Override
    public EvaluationCriteriaResponse updateCriterion(Long criterionId, EvaluationCriteriaRequest request) {
        EvaluationCriteria criteria = findCriterionById(criterionId);

        if (criteriaRepository.existsByCriterionNameAndCriterionIdNot(request.getCriterionName(), criterionId)) {
            throw new DuplicateResourceException("Tên tiêu chí đánh giá đã tồn tại");
        }

        criteria.setCriterionName(request.getCriterionName());
        criteria.setDescription(request.getDescription());
        criteria.setMaxScore(request.getMaxScore());

        return mapToResponse(criteriaRepository.save(criteria));
    }

    @Override
    public EvaluationCriteriaResponse deleteCriterion(Long criterionId) {
        EvaluationCriteria criteria = findCriterionById(criterionId);
        criteriaRepository.delete(criteria);
        return mapToResponse(criteria);
    }

    private EvaluationCriteria findCriterionById(Long criterionId) {
        return criteriaRepository.findById(criterionId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tiêu chí đánh giá có id = " + criterionId));
    }

    private EvaluationCriteriaResponse mapToResponse(EvaluationCriteria criteria) {
        return EvaluationCriteriaResponse.builder()
                .criterionId(criteria.getCriterionId())
                .criterionName(criteria.getCriterionName())
                .description(criteria.getDescription())
                .maxScore(criteria.getMaxScore())
                .createdAt(criteria.getCreatedAt())
                .updatedAt(criteria.getUpdatedAt())
                .build();
    }
}
