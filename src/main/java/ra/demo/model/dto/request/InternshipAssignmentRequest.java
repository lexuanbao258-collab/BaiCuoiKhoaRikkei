package ra.demo.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import ra.demo.common.AssignmentStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InternshipAssignmentRequest {
    @NotNull(message = "Student ID không được để trống")
    private Long studentId;

    @NotNull(message = "Mentor ID không được để trống")
    private Long mentorId;

    @NotNull(message = "Phase ID không được để trống")
    private Long phaseId;

    private AssignmentStatus status;
}
