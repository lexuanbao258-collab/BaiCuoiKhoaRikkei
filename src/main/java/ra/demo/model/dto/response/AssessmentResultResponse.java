package ra.demo.model.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AssessmentResultResponse {
    private Long resultId;
    private Long assignmentId;
    private Long studentId;
    private String studentName;
    private Long mentorId;
    private String mentorName;
    private Long roundId;
    private String roundName;
    private Long criterionId;
    private String criterionName;
    private BigDecimal maxScore;
    private BigDecimal score;
    private String comments;
    private Long evaluatedById;
    private String evaluatedByName;
    private LocalDateTime evaluationDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
