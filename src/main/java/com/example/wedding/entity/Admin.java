package com.example.wedding.entity;

import jakarta.persistence.*;

/**
 * [관리자 엔티티]
 *
 * - 관리자 로그인용 테이블
 * - 청첩장 관리자는 보통 1명 또는 소수
 */
@Entity
@Table(name = "admin")
public class Admin {

    @Id // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY) //자동으로 id값(기본키)을 1씩 증가시켜줌
    private Long id;

    // 관리자 로그인 아이디
    @Column(nullable = false, unique = true) //null 비허용 , 유니크값
    private String adminId;

    // 관리자 비밀번호
    @Column(nullable = false) // null 비허용
    private String adminPw;

    protected Admin() {
        // JPA 기본 생성자
    }

    public Admin(String adminId, String adminPw) {
        this.adminId = adminId;
        this.adminPw = adminPw;
    }

    public Long getId() {
        return id;
    }

    public String getAdminId() {
        return adminId;
    }

    public String getAdminPw() {
        return adminPw;
    }
}
