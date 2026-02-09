package com.example.wedding.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * [관리자 로그인 인터셉터]
 *
 * - 관리자 세션 여부 검사
 * - 없으면 로그인 페이지로 이동
 */
public class AdminLoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) throws Exception {

        HttpSession session = request.getSession(false);

        // 세션이 없거나 관리자 로그인 정보가 없으면
        if (session == null || session.getAttribute("ADMIN_LOGIN") == null) {
            response.sendRedirect("/admin/login");
            return false;
        }

        // 관리자면 요청 계속 진행
        return true;
    }
}
