package ra.demo.security.util;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import ra.demo.common.RoleName;
import ra.demo.model.entity.Users;
import ra.demo.security.principal.CustomUserDetails;

@Component
public class CurrentUserProvider {
    public Users getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication.getPrincipal().equals("anonymousUser")) {
            throw new AccessDeniedException("Người dùng chưa đăng nhập");
        }

        if (!(authentication.getPrincipal() instanceof CustomUserDetails customUserDetails)) {
            throw new AccessDeniedException("Không xác định được người dùng hiện tại");
        }

        return customUserDetails.getUsers();
    }

    public boolean isAdmin(Users users) {
        return users.getRole() == RoleName.ADMIN;
    }

    public boolean isMentor(Users users) {
        return users.getRole() == RoleName.MENTOR;
    }

    public boolean isStudent(Users users) {
        return users.getRole() == RoleName.STUDENT;
    }
}
