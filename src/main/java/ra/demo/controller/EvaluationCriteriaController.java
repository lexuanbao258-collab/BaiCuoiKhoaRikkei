package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.EvaluationCriteriaRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.EvaluationCriteriaResponse;
import ra.demo.service.EvaluationCriteriaService;

import java.util.List;

@RestController
@RequestMapping("/api/evaluation_criteria")
@RequiredArgsConstructor
public class EvaluationCriteriaController {
    private final EvaluationCriteriaService criteriaService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<EvaluationCriteriaResponse>>> getCriteria() {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách tiêu chí đánh giá thành công", criteriaService.getCriteria(), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{criterionId}")
    public ResponseEntity<ApiDataResponse<EvaluationCriteriaResponse>> getCriterionById(@PathVariable Long criterionId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin tiêu chí đánh giá thành công", criteriaService.getCriterionById(criterionId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<EvaluationCriteriaResponse>> insertCriterion(@Valid @RequestBody EvaluationCriteriaRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới tiêu chí đánh giá thành công", criteriaService.insertCriterion(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{criterionId}")
    public ResponseEntity<ApiDataResponse<EvaluationCriteriaResponse>> updateCriterion(@PathVariable Long criterionId, @Valid @RequestBody EvaluationCriteriaRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật tiêu chí đánh giá thành công", criteriaService.updateCriterion(criterionId, request), null, HttpStatus.OK), HttpStatus.OK);
    }

    @DeleteMapping("/{criterionId}")
    public ResponseEntity<ApiDataResponse<EvaluationCriteriaResponse>> deleteCriterion(@PathVariable Long criterionId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xóa tiêu chí đánh giá thành công", criteriaService.deleteCriterion(criterionId), null, HttpStatus.OK), HttpStatus.OK);
    }
}
