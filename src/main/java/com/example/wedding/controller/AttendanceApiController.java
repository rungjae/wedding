package com.example.wedding.controller;

import com.example.wedding.dto.AttendanceRequestDto;
import com.example.wedding.dto.AttendanceResponseDto;
import com.example.wedding.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceApiController {

    private final AttendanceService attendanceService;

    public AttendanceApiController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    /**
     * RSVP 참석 정보 저장 처리
     *
     * @Valid: DTO에 설정한 유효성 검사(@NotBlank, @Min 등)를 실행함
     * @RequestBody: 브라우저에서 보낸 JSON 데이터를 AttendanceRequestDto 객체로 자동 변환함
     */
    @PostMapping
    public AttendanceResponseDto submit(
            @Valid @RequestBody AttendanceRequestDto dto
    ) {
        // [비즈니스 로직] 참석 여부에 따른 인원수 보정
        // 참석(true)인 경우 입력된 인원수를 사용하고, 불참(false)인 경우 강제로 0명 처리함
        int companionCount = dto.getAttend() ? dto.getCompanionCount() : 0;

        // [DB 저장] 검증 및 가공된 데이터를 서비스 계층으로 전달하여 최종 저장
        attendanceService.save(
                dto.getName(),
                dto.getAttend(),
                companionCount
        );

        // [응답] 처리가 성공했음을 알리는 JSON 반환 (예: {"success": true})
        return new AttendanceResponseDto(true);
    }
}
