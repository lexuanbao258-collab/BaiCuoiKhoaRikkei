package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.InternshipPhaseRequest;
import ra.demo.model.dto.response.InternshipPhaseResponse;
import ra.demo.model.entity.InternshipPhase;
import ra.demo.repository.InternshipPhaseRepository;
import ra.demo.service.InternshipPhaseService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InternshipPhaseServiceImpl implements InternshipPhaseService {
    private final InternshipPhaseRepository phaseRepository;

    @Override
    public List<InternshipPhaseResponse> getPhases() {
        return phaseRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public InternshipPhaseResponse getPhaseById(Long phaseId) {
        return mapToResponse(findPhaseById(phaseId));
    }

    @Override
    public InternshipPhaseResponse insertPhase(InternshipPhaseRequest request) {
        validateDateRange(request);

        if (phaseRepository.existsByPhaseName(request.getPhaseName())) {
            throw new DuplicateResourceException("Tên giai đoạn thực tập đã tồn tại");
        }

        InternshipPhase phase = InternshipPhase.builder()
                .phaseName(request.getPhaseName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .description(request.getDescription())
                .build();

        return mapToResponse(phaseRepository.save(phase));
    }

    @Override
    public InternshipPhaseResponse updatePhase(Long phaseId, InternshipPhaseRequest request) {
        validateDateRange(request);

        InternshipPhase phase = findPhaseById(phaseId);

        if (phaseRepository.existsByPhaseNameAndPhaseIdNot(request.getPhaseName(), phaseId)) {
            throw new DuplicateResourceException("Tên giai đoạn thực tập đã tồn tại");
        }

        phase.setPhaseName(request.getPhaseName());
        phase.setStartDate(request.getStartDate());
        phase.setEndDate(request.getEndDate());
        phase.setDescription(request.getDescription());

        return mapToResponse(phaseRepository.save(phase));
    }

    @Override
    public InternshipPhaseResponse deletePhase(Long phaseId) {
        InternshipPhase phase = findPhaseById(phaseId);
        phaseRepository.delete(phase);
        return mapToResponse(phase);
    }

    private InternshipPhase findPhaseById(Long phaseId) {
        return phaseRepository.findById(phaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập có id = " + phaseId));
    }

    private void validateDateRange(InternshipPhaseRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidRequestException("Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu");
        }
    }

    private InternshipPhaseResponse mapToResponse(InternshipPhase phase) {
        return InternshipPhaseResponse.builder()
                .phaseId(phase.getPhaseId())
                .phaseName(phase.getPhaseName())
                .startDate(phase.getStartDate())
                .endDate(phase.getEndDate())
                .description(phase.getDescription())
                .createdAt(phase.getCreatedAt())
                .updatedAt(phase.getUpdatedAt())
                .build();
    }
}
