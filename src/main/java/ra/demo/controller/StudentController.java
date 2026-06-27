package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.StudentRequest;
import ra.demo.model.dto.request.StudentUpdateRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.StudentResponse;
import ra.demo.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<StudentResponse>>> getStudents() {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách sinh viên thành công", studentService.getStudents(), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<ApiDataResponse<StudentResponse>> getStudentById(@PathVariable Long studentId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin sinh viên thành công", studentService.getStudentById(studentId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<StudentResponse>> insertStudent(@Valid @RequestBody StudentRequest studentRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới sinh viên thành công", studentService.insertStudent(studentRequest), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<ApiDataResponse<StudentResponse>> updateStudent(@PathVariable Long studentId, @Valid @RequestBody StudentUpdateRequest studentUpdateRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật sinh viên thành công", studentService.updateStudent(studentId, studentUpdateRequest), null, HttpStatus.OK), HttpStatus.OK);
    }
}
