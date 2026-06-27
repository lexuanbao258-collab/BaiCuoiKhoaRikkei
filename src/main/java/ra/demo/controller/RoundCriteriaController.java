package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.RoundCriteriaRequest;
import ra.demo.model.dto.request.RoundCriteriaUpdateRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.RoundCriteriaResponse;
import ra.demo.service.RoundCriteriaService;

import java.util.List;

@RestController
@RequestMapping("/api/round_criteria")
@RequiredArgsConstructor
public class RoundCriteriaController {
    private final RoundCriteriaService roundCriteriaService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<RoundCriteriaResponse>>> getRoundCriteria(
            @RequestParam(name = "roundId", required = false) Long roundId,
            @RequestParam(name = "round_id", required = false) Long roundIdSnake
    ) {
        Long resolvedRoundId = roundId != null ? roundId : roundIdSnake;
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách tiêu chí trong đợt đánh giá thành công", roundCriteriaService.getRoundCriteria(resolvedRoundId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{roundCriterionId}")
    public ResponseEntity<ApiDataResponse<RoundCriteriaResponse>> getRoundCriterionById(@PathVariable Long roundCriterionId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin tiêu chí trong đợt đánh giá thành công", roundCriteriaService.getRoundCriterionById(roundCriterionId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<RoundCriteriaResponse>> insertRoundCriterion(@Valid @RequestBody RoundCriteriaRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm tiêu chí vào đợt đánh giá thành công", roundCriteriaService.insertRoundCriterion(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{roundCriterionId}")
    public ResponseEntity<ApiDataResponse<RoundCriteriaResponse>> updateRoundCriterion(@PathVariable Long roundCriterionId, @Valid @RequestBody RoundCriteriaUpdateRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật trọng số tiêu chí thành công", roundCriteriaService.updateRoundCriterion(roundCriterionId, request), null, HttpStatus.OK), HttpStatus.OK);
    }

    @DeleteMapping("/{roundCriterionId}")
    public ResponseEntity<ApiDataResponse<RoundCriteriaResponse>> deleteRoundCriterion(@PathVariable Long roundCriterionId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xóa tiêu chí khỏi đợt đánh giá thành công", roundCriteriaService.deleteRoundCriterion(roundCriterionId), null, HttpStatus.OK), HttpStatus.OK);
    }
}
