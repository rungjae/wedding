package com.example.wedding.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GuestbookResponseDto {
    private String name;
    private String content;
    private LocalDateTime createdAt;


    public GuestbookResponseDto(String name, String content, LocalDateTime createdAt) {
        this.name = name;
        this.content = content;
        this.createdAt = createdAt;
    }

    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // 예: "2026.02.03" 형태로 보내고 싶을 때
    public String getFormattedDate() {
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy.MM.dd"));
    }
}
