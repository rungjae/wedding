package com.example.wedding.dto;

/**
 * [RSVP 응답 DTO]
 *
 * - 서버에서 처리 결과를 프론트(JS)로 전달
 * - 지금은 성공 여부만 전달
 * - 추후 message, code 등을 추가 가능
 */
public class AttendanceResponseDto {

    // 처리 성공 여부
    private boolean success;

    /**
     * 기본 생성자
     */
    public AttendanceResponseDto() {
    }

    /**
     * 성공 여부를 받는 생성자
     */
    public AttendanceResponseDto(boolean success) {
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }
}
