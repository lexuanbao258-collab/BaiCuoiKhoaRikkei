package ra.demo.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import ra.demo.common.AssignmentStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AssignmentStatusRequest {
    @NotNull(message = "Trạng thái phân công không được để trống")
    private AssignmentStatus status;
}
