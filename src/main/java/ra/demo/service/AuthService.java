package ra.demo.service;

import ra.demo.model.dto.request.UserLogin;
import ra.demo.model.dto.response.JWTResponse;
import ra.demo.model.dto.response.UserResponse;

public interface AuthService {

    JWTResponse login(UserLogin userLogin);

    UserResponse getCurrentUser();

}