package ra.demo.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ra.demo.exception.CustomAccessDeniedHandler;
import ra.demo.security.jwt.JWTAuthFilter;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SpringSecurityConfig {

    private final JWTAuthFilter jwtAuthFilter;

    private final JWTAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);

        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                .accessDeniedHandler(customAccessDeniedHandler)
        );

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/api/auth/login",
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                ).permitAll()

                .requestMatchers(HttpMethod.GET, "/api/auth/me").hasAnyRole("ADMIN", "MENTOR", "STUDENT")

                .requestMatchers("/api/users/**").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/students").hasAnyRole("ADMIN", "MENTOR")
                .requestMatchers(HttpMethod.GET, "/api/students/*").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/students").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/students/*").hasAnyRole("ADMIN", "STUDENT")

                .requestMatchers(HttpMethod.GET, "/api/mentors").hasAnyRole("ADMIN", "STUDENT")
                .requestMatchers(HttpMethod.GET, "/api/mentors/*").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/mentors").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/mentors/*").hasAnyRole("ADMIN", "MENTOR")

                .requestMatchers(HttpMethod.GET, "/api/internship_phases", "/api/internship_phases/**").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/internship_phases").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/internship_phases/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/internship_phases/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/evaluation_criteria", "/api/evaluation_criteria/**").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/evaluation_criteria").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/evaluation_criteria/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/evaluation_criteria/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/assessment_rounds", "/api/assessment_rounds/**").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/assessment_rounds").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/assessment_rounds/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/assessment_rounds/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/round_criteria", "/api/round_criteria/**").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/round_criteria").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/round_criteria/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/round_criteria/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/internship_assignments", "/api/internship_assignments/**").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/internship_assignments").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/internship_assignments/*/status").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/assessment_results").hasAnyRole("ADMIN", "MENTOR", "STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/assessment_results").hasRole("MENTOR")
                .requestMatchers(HttpMethod.PUT, "/api/assessment_results/*").hasRole("MENTOR")

                .anyRequest().authenticated()
        );

        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
