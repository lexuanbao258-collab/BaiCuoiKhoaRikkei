package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.AssignmentStatusRequest;
import ra.demo.model.dto.request.InternshipAssignmentRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.InternshipAssignmentResponse;
import ra.demo.service.InternshipAssignmentService;

import java.util.List;

@RestController
@RequestMapping("/api/internship_assignments")
@RequiredArgsConstructor
public class InternshipAssignmentController {
    private final InternshipAssignmentService assignmentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<InternshipAssignmentResponse>>> getAssignments(
            @RequestParam(name = "studentId", required = false) Long studentId,
            @RequestParam(name = "student_id", required = false) Long studentIdSnake,
            @RequestParam(name = "mentorId", required = false) Long mentorId,
            @RequestParam(name = "mentor_id", required = false) Long mentorIdSnake,
            @RequestParam(name = "phaseId", required = false) Long phaseId,
            @RequestParam(name = "phase_id", required = false) Long phaseIdSnake
    ) {
        Long resolvedStudentId = studentId != null ? studentId : studentIdSnake;
        Long resolvedMentorId = mentorId != null ? mentorId : mentorIdSnake;
        Long resolvedPhaseId = phaseId != null ? phaseId : phaseIdSnake;
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách phân công thực tập thành công", assignmentService.getAssignments(resolvedStudentId, resolvedMentorId, resolvedPhaseId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{assignmentId}")
    public ResponseEntity<ApiDataResponse<InternshipAssignmentResponse>> getAssignmentById(@PathVariable Long assignmentId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin phân công thực tập thành công", assignmentService.getAssignmentById(assignmentId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<InternshipAssignmentResponse>> insertAssignment(@Valid @RequestBody InternshipAssignmentRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới phân công thực tập thành công", assignmentService.insertAssignment(request), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{assignmentId}/status")
    public ResponseEntity<ApiDataResponse<InternshipAssignmentResponse>> updateAssignmentStatus(@PathVariable Long assignmentId, @Valid @RequestBody AssignmentStatusRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật trạng thái phân công thực tập thành công", assignmentService.updateAssignmentStatus(assignmentId, request), null, HttpStatus.OK), HttpStatus.OK);
    }
}
