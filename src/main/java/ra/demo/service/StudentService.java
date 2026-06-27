package ra.demo.service;

import ra.demo.model.dto.request.StudentRequest;
import ra.demo.model.dto.request.StudentUpdateRequest;
import ra.demo.model.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {
    List<StudentResponse> getStudents();

    StudentResponse getStudentById(Long studentId);

    StudentResponse insertStudent(StudentRequest studentRequest);

    StudentResponse updateStudent(Long studentId, StudentUpdateRequest studentUpdateRequest);
}
