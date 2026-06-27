package ra.demo.model.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RoundCriteriaResponse {
    private Long roundCriterionId;
    private Long roundId;
    private String roundName;
    private Long criterionId;
    private String criterionName;
    private BigDecimal maxScore;
    private BigDecimal weight;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
