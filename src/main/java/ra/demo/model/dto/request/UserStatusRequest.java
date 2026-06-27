package ra.demo.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserStatusRequest {

    @NotNull(message = "Trạng thái tài khoản không được để trống")
    private Boolean isActive;
}
