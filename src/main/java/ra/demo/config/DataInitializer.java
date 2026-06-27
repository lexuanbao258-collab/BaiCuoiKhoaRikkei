package ra.demo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import ra.demo.common.RoleName;
import ra.demo.model.entity.Users;
import ra.demo.repository.UserRepository;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initDefaultAdmin() {
        return args -> {
            if (userRepository.count() == 0) {
                Users admin = Users.builder()
                        .username("admin")
                        .passwordHash(passwordEncoder.encode("123456"))
                        .fullName("Default Admin")
                        .email("admin@gmail.com")
                        .phoneNumber("0900000000")
                        .role(RoleName.ADMIN)
                        .isActive(true)
                        .build();
                userRepository.save(admin);
            }
        };
    }
}
