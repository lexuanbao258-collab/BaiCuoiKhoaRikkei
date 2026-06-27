package ra.demo.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.demo.common.RoleName;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserRoleRequest {
    @NotNull(message = "Vai trò không được để trống")
    private RoleName role;
}
