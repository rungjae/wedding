package com.example.wedding.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "guestbook")
public class Guestbook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id(기본키) 값을 자동으로 샏성해줌
    private Long id; // 기본키

    @Column(nullable = false) // 이름은 필수
    private String name; // 이름

    @Column(nullable = false, columnDefinition = "TEXT") // 긴 메시지를 위해 TEXT 타입 권장
    private String content; // 방명록 내용

    @Column(name = "created_at")
    private LocalDateTime createdAt; // 작성 시간

    // JPA용 기본 생성자
    protected Guestbook() {
    }

    // 데이터 저장용 생성자
    public Guestbook(String name, String content) {
        this.name = name;
        this.content = content;
    }

    // 저장 직전 시간 자동 세팅
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Getter들 (화면에 보여주기 위해 필요)
    public Long getId() {
        return id;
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

}
