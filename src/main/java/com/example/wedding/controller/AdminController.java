package com.example.wedding.controller;

import com.example.wedding.dto.InvitationAdminDto;
import com.example.wedding.interceptor.CsrfInterceptor;
import com.example.wedding.service.AttendanceService;
import com.example.wedding.service.InvitationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
/**
 * [청첩장 관리자 컨트롤러]
 *
 * - 청첩장 자체 정보 관리
 *   (신랑/신부 이름, 결혼 날짜, 장소, 메인 문구 등)
 *
 * 역할 요약
 * - 관리자 전용
 * - 청첩장 정보 조회 및 저장/수정 담당
 * - 참석자 정보와는 책임 분리
 *
 * 담당 View
 * - templates/admin.html
 */
@Controller
public class AdminController {

    private final InvitationService invitationService;

    public AdminController(InvitationService invitationService,
                           AttendanceService attendanceService) {
        this.invitationService = invitationService;
    }

    @GetMapping("/admin")
    public String adminForm(Model model, HttpSession session){
        model.addAttribute("invitation", invitationService.getAdminInvitation());
        model.addAttribute("csrfToken", session.getAttribute(CsrfInterceptor.CSRF_SESSION_KEY));
        return "admin/admin-main";
    }

    @PostMapping("/admin") // html에있는 form태그에서부터 데이터가 전달됨  --> <form action="/admin" method="post">
    public String saveInvitation(InvitationAdminDto dto) {
        invitationService.saveOrUpdate(dto);
        return "redirect:/"; // 저장 후 메인화면으로 이동
    }
}
