package com.example.wedding.controller;

import com.example.wedding.entity.Admin;
import com.example.wedding.interceptor.CsrfInterceptor;
import com.example.wedding.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

/**
 * [관리자 로그인 컨트롤러]
 */
@Controller
public class AdminLoginController {

    private final AdminService adminService;

    public AdminLoginController(AdminService adminService) {
        this.adminService = adminService;
    }

    /**
     * 관리자 로그인 페이지 화면
     */
    @GetMapping("/admin/login")
    public String loginPage() {
        return "admin/admin-login"; // templates/admin/admin-login.html 파일이 있어야 함
    }

    /**
     * 관리자 로그인 처리
     */
    @PostMapping("/admin/login")
    public String adminLogin(
            @RequestParam String adminId,
            @RequestParam String adminPw,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {

        // 1. 관리자 로그인 검증 (DB 조회)
        Admin admin = adminService.login(adminId, adminPw);

        // 2. 로그인 실패
        if (admin == null) {
            // 일회성 데이터 전달 (세션을 거쳐 리다이렉트 후 바로 소멸됨)
            redirectAttributes.addFlashAttribute("error", "아이디 또는 비밀번호가 일치하지 않습니다.");
            return "redirect:/admin/login";
        }

        // 3. 로그인 성공 → 세션에 관리자 정보 저장
        session.setAttribute("ADMIN_LOGIN", true);
        session.setAttribute("ADMIN_ID", admin.getId());
        // CSRF 토큰 발급 (로그인 이후 상태 변경 요청 검증용)
        session.setAttribute(CsrfInterceptor.CSRF_SESSION_KEY, UUID.randomUUID().toString());

        // 4. 관리자 메인 페이지 이동
        return "redirect:/admin";
    }

    /**
     * 관리자 로그아웃 처리
     */
    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        // 세션 무효화 (모든 데이터 삭제)
        session.invalidate();
        return "redirect:/"; // 메인 페이지로 돌아감
    }
}
