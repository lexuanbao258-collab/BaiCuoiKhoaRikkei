package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.UserLogin;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.JWTResponse;
import ra.demo.model.dto.response.UserResponse;
import ra.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<JWTResponse>> login(@Valid @RequestBody UserLogin userLogin) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Đăng nhập thành công",
                authService.login(userLogin),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/me")
    public ResponseEntity<ApiDataResponse<UserResponse>> getCurrentUser() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin người dùng đang đăng nhập thành công",
                authService.getCurrentUser(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

}