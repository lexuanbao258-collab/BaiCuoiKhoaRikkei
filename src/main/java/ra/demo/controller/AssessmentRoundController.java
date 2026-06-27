package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.AssessmentRoundRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.AssessmentRoundResponse;
import ra.demo.service.AssessmentRoundService;

import java.util.List;

@RestController
@RequestMapping("/api/assessment_rounds")
@RequiredArgsConstructor
public class AssessmentRoundController {
    private final AssessmentRoundService roundService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<AssessmentRoundResponse>>> getRounds(
            @RequestParam(name = "phaseId", required = false) Long phaseId,
            @RequestParam(name = "phase_id", required = false) Long phaseIdSnake
    ) {
        Long resolvedPhaseId = phaseId != null ? phaseId : phaseIdSnake;
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách đợt đánh giá thành công", roundService.getRounds(resolvedPhaseId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{roundId}")
    public ResponseEntity<ApiDataResponse<AssessmentRoundResponse>> getRoundById(@PathVariable Long roundId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin đợt đánh giá thành công", roundService.getRoundById(roundId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<AssessmentRoundResponse>> insertRound(@Valid @RequestBody AssessmentRoundRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới đợt đánh giá thành công", roundService.insertRound(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{roundId}")
    public ResponseEntity<ApiDataResponse<AssessmentRoundResponse>> updateRound(@PathVariable Long roundId, @Valid @RequestBody AssessmentRoundRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật đợt đánh giá thành công", roundService.updateRound(roundId, request), null, HttpStatus.OK), HttpStatus.OK);
    }

    @DeleteMapping("/{roundId}")
    public ResponseEntity<ApiDataResponse<AssessmentRoundResponse>> deleteRound(@PathVariable Long roundId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xóa đợt đánh giá thành công", roundService.deleteRound(roundId), null, HttpStatus.OK), HttpStatus.OK);
    }
}
