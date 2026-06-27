package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.AssessmentResultRequest;
import ra.demo.model.dto.request.AssessmentResultUpdateRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.AssessmentResultResponse;
import ra.demo.service.AssessmentResultService;

import java.util.List;

@RestController
@RequestMapping("/api/assessment_results")
@RequiredArgsConstructor
public class AssessmentResultController {
    private final AssessmentResultService resultService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<AssessmentResultResponse>>> getResults(
            @RequestParam(name = "assignmentId", required = false) Long assignmentId,
            @RequestParam(name = "assignment_id", required = false) Long assignmentIdSnake
    ) {
        Long resolvedAssignmentId = assignmentId != null ? assignmentId : assignmentIdSnake;
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách kết quả đánh giá thành công", resultService.getResults(resolvedAssignmentId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<AssessmentResultResponse>> insertResult(@Valid @RequestBody AssessmentResultRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới kết quả đánh giá thành công", resultService.insertResult(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{resultId}")
    public ResponseEntity<ApiDataResponse<AssessmentResultResponse>> updateResult(@PathVariable Long resultId, @Valid @RequestBody AssessmentResultUpdateRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật kết quả đánh giá thành công", resultService.updateResult(resultId, request), null, HttpStatus.OK), HttpStatus.OK);
    }
}
