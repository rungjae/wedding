package com.example.wedding.dto;

import jakarta.validation.constraints.NotBlank;

public class GuestbookRequestDto {

    @NotBlank(message = "성함을 입력해주세요.")
    private String name;

    @NotBlank(message = "내용을 입력해주세요.")
    private String content;

    // 기본 생성자 (JSON 변환을 위해 필수!)
    public GuestbookRequestDto() {
    }

    public GuestbookRequestDto(String name, String content) {
        this.name = name;
        this.content = content;
    }

    // Getter들 (데이터를 꺼내 쓰기 위해 필요)
    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }
}