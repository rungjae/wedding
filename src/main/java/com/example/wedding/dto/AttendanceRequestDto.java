package com.example.wedding.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * [RSVP 참석 요청 DTO]
 *
 * - index 페이지에서 입력한 참석 정보를 서버로 전달하기 위한 객체
 * - 화면(View)이나 DB(Entity)와 직접 연결되지 않음
 * - "데이터 전달 전용" 클래스
 */
public class AttendanceRequestDto {

    // 하객 이름
    @NotBlank(message = "이름은 필수입니다.")
    private String name;

    // 참석 여부 (true = 참석, false = 불참)
    @NotNull(message = "참석 여부는 필수입니다.")
    private Boolean attend;

    // 동반 인원 수 (0 이상)
    @Min(value = 0, message = "동반 인원은 0 이상이어야 합니다.")
    private Integer companionCount;

    /**
     * 기본 생성자
     *
     * - Spring이 JSON을 객체로 변환할 때 반드시 필요
     */
    public AttendanceRequestDto() {
    }

    /**
     * 전체 필드 생성자
     */
    public AttendanceRequestDto(String name, Boolean attend, Integer companionCount) {
        this.name = name;
        this.attend = attend;
        this.companionCount = companionCount;
    }

    // ===== getter =====

    public String getName() {
        return name;
    }

    public Boolean getAttend() {
        return attend;
    }

    public Integer getCompanionCount() {
        return companionCount;
    }
}
