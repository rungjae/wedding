package com.example.wedding.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * [CSRF 방어 인터셉터]
 *
 * - 로그인 시 세션에 발급한 CSRF 토큰과 요청 파라미터(_csrf)/헤더(X-CSRF-TOKEN)를 비교
 * - GET 등 상태를 변경하지 않는 요청은 검사하지 않음
 * - 관리자 세션 자체는 AdminLoginInterceptor가 먼저 검증하므로,
 *   여기서는 상태 변경 요청(POST/PUT/PATCH/DELETE)에 대해서만 토큰 일치 여부를 확인
 */
public class CsrfInterceptor implements HandlerInterceptor {

    public static final String CSRF_SESSION_KEY = "CSRF_TOKEN";
    private static final String CSRF_PARAM = "_csrf";
    private static final String CSRF_HEADER = "X-CSRF-TOKEN";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) throws Exception {

        String method = request.getMethod();
        if (!isStateChanging(method)) {
            return true;
        }

        HttpSession session = request.getSession(false);
        String sessionToken = session == null ? null : (String) session.getAttribute(CSRF_SESSION_KEY);

        String requestToken = request.getParameter(CSRF_PARAM);
        if (requestToken == null) {
            requestToken = request.getHeader(CSRF_HEADER);
        }

        if (sessionToken == null || requestToken == null || !sessionToken.equals(requestToken)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("CSRF 토큰이 유효하지 않습니다.");
            return false;
        }

        return true;
    }

    private boolean isStateChanging(String method) {
        return "POST".equalsIgnoreCase(method)
                || "PUT".equalsIgnoreCase(method)
                || "PATCH".equalsIgnoreCase(method)
                || "DELETE".equalsIgnoreCase(method);
    }
}
