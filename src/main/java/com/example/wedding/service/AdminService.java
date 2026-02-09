package com.example.wedding.service;

import com.example.wedding.entity.Admin;
import com.example.wedding.repository.AdminRepository;
import com.example.wedding.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * [관리자 서비스]
 *
 * - 관리자 로그인 검증 담당
 */
@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * 관리자 로그인 검증
     *
     * @return 로그인 성공 시 Admin 반환, 실패 시 null
     */
    public Admin login(String adminId, String adminPw) {

        // 1. 아이디로 관리자 조회 Optional -> 값이 있을수도 있고 없을 수도 있는 객체를 감싸줌 -> 값이 있는지 없는지를 안전하게 처리할 수 있는 여러 메서드를 제공
        Optional<Admin> optionalAdmin = adminRepository.findByAdminId(adminId);

        // 2. 아이디가 존재하지 않으면 실패
        if (optionalAdmin.isEmpty()) {
            return null;
        }

        Admin admin = optionalAdmin.get(); //DB에저장된 아이디,비번꺼내기 >  값이 있을 경우 꺼내오기 (없으면 예외 발생)

        // 3. 비밀번호 비교
        // 시큐리티 대신 직접 만든 유틸리티로 비교
        if (!PasswordUtil.matches(adminPw, admin.getAdminPw())) {
            return null;
        }
        // 4. 로그인 성공
        return admin;
    }
}
