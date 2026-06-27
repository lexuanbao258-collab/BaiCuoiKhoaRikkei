package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.common.RoleName;
import ra.demo.exception.BusinessException;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.request.UserRequest;
import ra.demo.model.dto.request.UserRoleRequest;
import ra.demo.model.dto.request.UserStatusRequest;
import ra.demo.model.dto.request.UserUpdateRequest;
import ra.demo.model.dto.response.UserResponse;
import ra.demo.model.entity.Users;
import ra.demo.repository.UserRepository;
import ra.demo.service.UserService;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public List<UserResponse> getUsers(String role) {
        List<Users> usersList;

        if (role == null || role.isBlank()) {
            usersList = userRepository.findAll();
        } else {
            RoleName roleName;
            try {
                roleName = RoleName.valueOf(role.toUpperCase());
            } catch (IllegalArgumentException ex) {
                throw new InvalidRequestException("Vai trò không hợp lệ. Chỉ chấp nhận ADMIN, MENTOR, STUDENT");
            }

            usersList = userRepository.findByRole(roleName);
        }

        return usersList.stream()
                .map(this::mapToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long userId) {
        Users users = findUserById(userId);
        return mapToUserResponse(users);
    }

    @Override
    public UserResponse insertUser(UserRequest userRequest) {
        if (userRepository.existsByUsername(userRequest.getUsername())) {
            throw new DuplicateResourceException("Tên đăng nhập đã tồn tại");
        }

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new DuplicateResourceException("Email đã tồn tại");
        }

        Users users = Users.builder()
                .username(userRequest.getUsername())
                .passwordHash(passwordEncoder.encode(userRequest.getPassword()))
                .fullName(userRequest.getFullName())
                .email(userRequest.getEmail())
                .phoneNumber(userRequest.getPhoneNumber())
                .role(userRequest.getRole())
                .isActive(true)
                .build();

        return mapToUserResponse(userRepository.save(users));
    }

    @Override
    public UserResponse updateUser(Long userId, UserUpdateRequest userUpdateRequest) {
        Users users = findUserById(userId);

        if (userRepository.existsByEmailAndUserIdNot(userUpdateRequest.getEmail(), userId)) {
            throw new DuplicateResourceException("Email đã tồn tại");
        }

        users.setFullName(userUpdateRequest.getFullName());
        users.setEmail(userUpdateRequest.getEmail());
        users.setPhoneNumber(userUpdateRequest.getPhoneNumber());

        return mapToUserResponse(userRepository.save(users));
    }

    @Override
    public UserResponse updateUserStatus(Long userId, UserStatusRequest userStatusRequest) {
        Users users = findUserById(userId);

        users.setIsActive(userStatusRequest.getIsActive());

        return mapToUserResponse(userRepository.save(users));
    }

    @Override
    public UserResponse updateUserRole(Long userId, UserRoleRequest userRoleRequest) {
        Users users = findUserById(userId);

        if (users.getRole() == RoleName.ADMIN) {
            throw new BusinessException("Không được thay đổi quyền của tài khoản ADMIN");
        }

        users.setRole(userRoleRequest.getRole());

        return mapToUserResponse(userRepository.save(users));
    }

    @Override
    public UserResponse deleteUser(Long userId) {
        Users users = findUserById(userId);

        userRepository.delete(users);

        return mapToUserResponse(users);
    }

    private Users findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng có id = " + userId));
    }

    private UserResponse mapToUserResponse(Users users) {
        return UserResponse.builder()
                .userId(users.getUserId())
                .username(users.getUsername())
                .fullName(users.getFullName())
                .email(users.getEmail())
                .phoneNumber(users.getPhoneNumber())
                .role(users.getRole())
                .isActive(users.getIsActive())
                .createdAt(users.getCreatedAt())
                .updatedAt(users.getUpdatedAt())
                .build();
    }
}
