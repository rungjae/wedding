package com.example.wedding.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * [시큐리티 설정]
 *
 * - spring-boot-starter-security는 PasswordEncoder(BCrypt) 용도로만 사용
 * - 자동 구성되는 기본 로그인 폼/HTTP Basic/필터체인은 전부 비활성화하고
 *   기존 커스텀 세션 인증(AdminLoginInterceptor)이 그대로 동작하도록 모든 요청을 permitAll 처리
 * - CSRF 방어는 Spring Security가 아닌 별도의 CsrfInterceptor에서 처리하므로 여기서는 비활성화
 */
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .csrf(csrf -> csrf.disable())
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable());
        return http.build();
    }
}
