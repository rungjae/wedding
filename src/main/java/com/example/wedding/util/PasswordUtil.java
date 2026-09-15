package com.example.wedding.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder();

    // 비밀번호를 BCrypt로 해싱하는 메서드
    public static String encode(String rawPassword) {
        return ENCODER.encode(rawPassword);
    }

    // 입력한 비번과 DB 비번이 맞는지 확인하는 메서드
    public static boolean matches(String rawPassword, String encodedPassword) {
        return ENCODER.matches(rawPassword, encodedPassword);
    }
}
