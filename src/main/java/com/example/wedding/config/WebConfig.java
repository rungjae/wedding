package com.example.wedding.config;

import com.example.wedding.interceptor.AdminLoginInterceptor;
import com.example.wedding.interceptor.CsrfInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * [웹 설정]
 *
 * - 인터셉터 등록
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new AdminLoginInterceptor()) // AdminLoginInterceptor라는 클래스를 인터셉터로 등록
                .addPathPatterns("/admin/**") // admin/으로 시작하는 모든 요청 주소를 인터셉터로 검사하겠다는 뜻입니다.
                .excludePathPatterns( // 해당 주소는 검사 안함
                        "/admin/login",
                        "/admin/logout"
                );

        registry.addInterceptor(new CsrfInterceptor()) // 로그인 이후 상태 변경 요청(POST 등)에 CSRF 토큰 검증
                .addPathPatterns("/admin/**")
                .excludePathPatterns(
                        "/admin/login",
                        "/admin/logout"
                );
    }
}
