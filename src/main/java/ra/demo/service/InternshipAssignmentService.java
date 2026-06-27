package ra.demo.service;

import ra.demo.model.dto.request.AssignmentStatusRequest;
import ra.demo.model.dto.request.InternshipAssignmentRequest;
import ra.demo.model.dto.response.InternshipAssignmentResponse;

import java.util.List;

public interface InternshipAssignmentService {
    List<InternshipAssignmentResponse> getAssignments(Long studentId, Long mentorId, Long phaseId);

    InternshipAssignmentResponse getAssignmentById(Long assignmentId);

    InternshipAssignmentResponse insertAssignment(InternshipAssignmentRequest request);

    InternshipAssignmentResponse updateAssignmentStatus(Long assignmentId, AssignmentStatusRequest request);
}
