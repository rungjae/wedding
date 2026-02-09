package com.example.wedding.controller;

import com.example.wedding.dto.GuestbookResponseDto;
import com.example.wedding.dto.InvitationViewDto;
import com.example.wedding.service.GuestbookService;
import com.example.wedding.service.InvitationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

/**
 * [일반 사용자용 메인 컨트롤러]
 *
 * - 모바일 청첩장 메인 화면을 담당
 * - 하객이 최초로 접속하는 진입 지점 (/)
 * - 가장 최근에 등록된 청첩장 정보를 조회하여 화면에 전달
 *
 * 역할 요약
 * - 조회(Read) 전용
 * - 청첩장 데이터 수정/저장 기능 없음
 *
 * 담당 View
 * - templates/index.html
 */
@Controller
public class HomeController {

    private final InvitationService invitationService;
    private final GuestbookService guestbookService;

    public HomeController(InvitationService invitationService, GuestbookService guestbookService){
        this.invitationService = invitationService;
        this.guestbookService = guestbookService;
    }

    /**
     * index 페이지 텍스트(메인)
     * @param model
     * @return
     */
    @GetMapping("/")
    public String home(Model model) {
        InvitationViewDto dto = invitationService.getInvitation();

        // 추가: 방명록 리스트 조회 (최신순)
        List<GuestbookResponseDto> guestbooks = guestbookService.findAllGuestbooks();
        model.addAttribute("guestbooks", guestbooks);

        // LocalDateTime에서 LocalDate 추출 (시간 제외 날짜 정보만 사용)
        LocalDate date = dto.getWeddingDate().toLocalDate();

        // 1일의 요일 계산 (일요일 0, 월요일 1 ... 토요일 6)
        int startDayOfWeek = date.withDayOfMonth(1).getDayOfWeek().getValue() % 7;
        // 해당 월의 마지막 날짜 (28, 30, 31 등)
        int lastDay = date.lengthOfMonth();

        model.addAttribute("invitation", dto);
        model.addAttribute("startDayOfWeek", startDayOfWeek);
        model.addAttribute("lastDay", lastDay);

        return "index"; // templates/index.html을 반환
    }

}
