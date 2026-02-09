package com.example.wedding.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordUtil {

    // 비밀번호를 SHA-256으로 해싱하는 메서드
    public static String encode(String rawPassword) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            // 보안을 더 강화하려면 여기에 특정 문자열(Salt)을 추가할 수 있습니다.
            String salt = "wedding_project_2026";
            byte[] hash = md.digest((rawPassword + salt).getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("암호화 알고리즘을 찾을 수 없습니다.", e);
        }
    }

    // 입력한 비번과 DB 비번이 맞는지 확인하는 메서드
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encode(rawPassword).equals(encodedPassword);
    }

    // 직접 암호화 결과 출력
    public static void main(String[] args) {

        System.out.println("결과: " + encode("rungjae"));
    }
}
