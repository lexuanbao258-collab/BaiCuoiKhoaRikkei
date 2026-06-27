package ra.demo.model.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MentorResponse {
    private Long mentorId;
    private Long userId;
    private String username;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String department;
    private String academicRank;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
