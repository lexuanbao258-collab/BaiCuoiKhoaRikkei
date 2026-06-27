package ra.demo.service;

import ra.demo.model.dto.request.UserRequest;
import ra.demo.model.dto.request.UserRoleRequest;
import ra.demo.model.dto.request.UserStatusRequest;
import ra.demo.model.dto.request.UserUpdateRequest;
import ra.demo.model.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getUsers(String role);

    UserResponse getUserById(Long userId);

    UserResponse insertUser(UserRequest userRequest);

    UserResponse updateUser(Long userId, UserUpdateRequest userUpdateRequest);

    UserResponse updateUserStatus(Long userId, UserStatusRequest userStatusRequest);

    UserResponse updateUserRole(Long userId, UserRoleRequest userRoleRequest);

    UserResponse deleteUser(Long userId);
}
