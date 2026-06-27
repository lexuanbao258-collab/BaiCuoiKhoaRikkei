package ra.demo.model.dto.response;

import lombok.*;
import ra.demo.common.AssignmentStatus;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InternshipAssignmentResponse {
    private Long assignmentId;
    private Long studentId;
    private String studentCode;
    private String studentName;
    private Long mentorId;
    private String mentorName;
    private Long phaseId;
    private String phaseName;
    private LocalDateTime assignedDate;
    private AssignmentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
