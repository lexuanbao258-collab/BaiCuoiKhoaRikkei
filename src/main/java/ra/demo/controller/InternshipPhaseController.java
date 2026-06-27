package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.InternshipPhaseRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.InternshipPhaseResponse;
import ra.demo.service.InternshipPhaseService;

import java.util.List;

@RestController
@RequestMapping("/api/internship_phases")
@RequiredArgsConstructor
public class InternshipPhaseController {
    private final InternshipPhaseService phaseService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<InternshipPhaseResponse>>> getPhases() {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách giai đoạn thực tập thành công", phaseService.getPhases(), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{phaseId}")
    public ResponseEntity<ApiDataResponse<InternshipPhaseResponse>> getPhaseById(@PathVariable Long phaseId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin giai đoạn thực tập thành công", phaseService.getPhaseById(phaseId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<InternshipPhaseResponse>> insertPhase(@Valid @RequestBody InternshipPhaseRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới giai đoạn thực tập thành công", phaseService.insertPhase(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{phaseId}")
    public ResponseEntity<ApiDataResponse<InternshipPhaseResponse>> updatePhase(@PathVariable Long phaseId, @Valid @RequestBody InternshipPhaseRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật giai đoạn thực tập thành công", phaseService.updatePhase(phaseId, request), null, HttpStatus.OK), HttpStatus.OK);
    }

    @DeleteMapping("/{phaseId}")
    public ResponseEntity<ApiDataResponse<InternshipPhaseResponse>> deletePhase(@PathVariable Long phaseId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xóa giai đoạn thực tập thành công", phaseService.deletePhase(phaseId), null, HttpStatus.OK), HttpStatus.OK);
    }
}
