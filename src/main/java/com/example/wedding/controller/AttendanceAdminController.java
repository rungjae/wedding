package com.example.wedding.controller;


import com.example.wedding.entity.Attendance;
import com.example.wedding.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * [관리자 참석자 현황 컨트롤러]
 *
 * - 하객 참석 현황 조회
 * - 참석자 목록 조회
 * - 검색 및 필터링 (이름 / 참석 여부 / 동반 인원)
 * - 총 참석 인원 집계
 *
 * 역할 요약
 * - 관리자 전용
 * - 조회(Read) 전용
 * - 참석 데이터 저장/수정 없음
 *
 * 담당 View
 * - templates/admin/attendance-list.html
 */
@Controller
@RequestMapping("/admin/attendance")
public class AttendanceAdminController {

    private final AttendanceService attendanceService;

    public AttendanceAdminController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    /**
     * 참석자 현황 화면
     */
    @GetMapping
    public String list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean attend,
            @RequestParam(required = false) Integer companion,
            Model model) {

        // 검색 및 필터 결과
        List<Attendance> list = attendanceService.search(name, attend, companion);

        // 총 참석 인원
        int totalCount = attendanceService.getTotalAttendeeCount();

        model.addAttribute("attendances", list);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("resultCount", list.size());

        return "admin/attendance-list";
    }
}
