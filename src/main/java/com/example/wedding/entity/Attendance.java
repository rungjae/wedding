package com.example.wedding.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 참석자 이름
    @Column(nullable = false)
    private String name;

    // 참석 여부 (true = 참석, false = 불참)
    @Column(nullable = false)
    private boolean attending;

    // 제출 시간
    private LocalDateTime createdAt;

    //동반인원 카운트
    private int companionCount;

    // setter
    public void setName(String name) {
        this.name = name;
    }


    // ===== getter =====

    public String getName() {
        return name;
    }

    public boolean isAttending() {      // ✅ 이게 핵심
        return attending;
    }

    public int getCompanionCount() {
        return companionCount;
    }

    public LocalDateTime getCreatedAt() {   // ✅ 관리자 화면용
        return createdAt;
    }

    protected Attendance() {
        // JPA 전용 기본 생성자
    }

    public Attendance(String name, boolean attending, int companionCount) {
        this.name = name;
        this.attending = attending;
        this.companionCount = companionCount;
        // createdAt은 영속화 직전에 @PrePersist에서 자동 세팅된다
    }

    // @PrePersist의 의미->엔티티가 DB에 INSERT 되기 직전 즉, EntityManager.persist()가 호출되기 직전  Spring Data JPA에서는 repository.save() 내부에서 자동 발생
    //엔티티가 저장되기 전에 실행
    @PrePersist
    private void onCreate() {
        this.createdAt = LocalDateTime.now();
    }


    public static Attendance create(String name, boolean attending, int companionCount){
        return new Attendance(name, attending, companionCount);
    }

}
