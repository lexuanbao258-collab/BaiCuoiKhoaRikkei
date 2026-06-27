package ra.demo.model.dto.response;
import lombok.*;
import ra.demo.common.RoleName;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class JWTResponse {

    private String accessToken;

    private String tokenType;

    private Long userId;

    private String username;

    private String fullName;

    private String email;

    private RoleName role;

}