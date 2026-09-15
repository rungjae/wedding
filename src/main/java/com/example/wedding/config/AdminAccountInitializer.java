package com.example.wedding.config;

import com.example.wedding.entity.Admin;
import com.example.wedding.repository.AdminRepository;
import com.example.wedding.util.PasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * [관리자 초기 계정 생성]
 *
 * - 애플리케이션 최초 기동 시 admin 테이블에 계정이 하나도 없으면 기본 관리자 계정을 생성한다
 * - 비밀번호는 소스코드에 하드코딩하지 않고 환경변수(ADMIN_INIT_PASSWORD)로만 주입받는다
 * - 환경변수가 없으면 계정을 생성하지 않고 경고 로그만 남긴다 (평문 기본값 금지)
 */
@Component
public class AdminAccountInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminAccountInitializer.class);

    private final AdminRepository adminRepository;
    private final String initId;
    private final String initPassword;

    public AdminAccountInitializer(
            AdminRepository adminRepository,
            @Value("${admin.init.id:admin}") String initId,
            @Value("${admin.init.password:}") String initPassword
    ) {
        this.adminRepository = adminRepository;
        this.initId = initId;
        this.initPassword = initPassword;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (adminRepository.count() > 0) {
            return; // 이미 관리자 계정이 존재하면 아무것도 하지 않음
        }

        if (initPassword == null || initPassword.isBlank()) {
            log.warn("관리자 계정이 없지만 ADMIN_INIT_PASSWORD 환경변수가 설정되지 않아 " +
                    "초기 관리자 계정(id={})을 생성하지 않았습니다. " +
                    "ADMIN_INIT_ID, ADMIN_INIT_PASSWORD 환경변수를 설정한 뒤 서버를 다시 시작해주세요.", initId);
            return;
        }

        Admin admin = new Admin(initId, PasswordUtil.encode(initPassword));
        adminRepository.save(admin);

        log.info("초기 관리자 계정을 생성했습니다. adminId={}", initId);
    }
}
