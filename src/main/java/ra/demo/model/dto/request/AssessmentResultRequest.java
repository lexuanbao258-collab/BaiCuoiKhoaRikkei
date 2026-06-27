package ra.demo.model.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AssessmentResultRequest {
    @NotNull(message = "Assignment ID không được để trống")
    private Long assignmentId;

    @NotNull(message = "Round ID không được để trống")
    private Long roundId;

    @NotNull(message = "Criterion ID không được để trống")
    private Long criterionId;

    @NotNull(message = "Điểm không được để trống")
    @DecimalMin(value = "0.00", message = "Điểm không được nhỏ hơn 0")
    private BigDecimal score;

    private String comments;
}
