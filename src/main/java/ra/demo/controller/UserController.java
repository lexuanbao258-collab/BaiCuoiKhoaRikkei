package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.UserRequest;
import ra.demo.model.dto.request.UserRoleRequest;
import ra.demo.model.dto.request.UserStatusRequest;
import ra.demo.model.dto.request.UserUpdateRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.UserResponse;
import ra.demo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<UserResponse>>> getUsers(
            @RequestParam(name = "role", required = false) String role
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách người dùng thành công",
                userService.getUsers(role),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiDataResponse<UserResponse>> getUserById(@PathVariable Long userId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin người dùng " + userId + " thành công",
                userService.getUserById(userId),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<UserResponse>> insertUser(@Valid @RequestBody UserRequest userRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới người dùng thành công",
                userService.insertUser(userRequest),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiDataResponse<UserResponse>> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật người dùng " + userId + " thành công",
                userService.updateUser(userId, userUpdateRequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PutMapping("/{userId}/status")
    public ResponseEntity<ApiDataResponse<UserResponse>> updateUserStatus(
            @PathVariable Long userId,
            @Valid @RequestBody UserStatusRequest userStatusRequest
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật trạng thái người dùng " + userId + " thành công",
                userService.updateUserStatus(userId, userStatusRequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<ApiDataResponse<UserResponse>> updateUserRole(
            @PathVariable Long userId,
            @Valid @RequestBody UserRoleRequest userRoleRequest
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật vai trò người dùng " + userId + " thành công",
                userService.updateUserRole(userId, userRoleRequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiDataResponse<UserResponse>> deleteUser(@PathVariable Long userId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xóa người dùng " + userId + " thành công",
                userService.deleteUser(userId),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

}
