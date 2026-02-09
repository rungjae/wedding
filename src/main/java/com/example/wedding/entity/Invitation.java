package com.example.wedding.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity //해당 클래스는 DB테이블이다-> Invitation 클래스는 DB에 저장될 데이터라는 것을 의미
@Table(name = "invitation") //DB테이블 이름을 명시적으로 지정 -> invitation 이라고 테이블 이름을 지정
public class Invitation {
    @Id //해당컬럼이 PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id 값을 DB가 자동으로 생성. 우리가id를 직접넣지않음. 실무에서 많이쓰임
    private Long id;

    @Column(name = "groom_name") // 실무표준패턴 DB : snake_case , Java : snakeName
    private String groomName; // 신랑 성함

    @Column(name = "bride_name")
    private String brideName; //신부 성함

    @Column(name = "groom_father_name")
    private String groomFatherName; //신랑 아버지 성함

    @Column(name = "groom_mother_name")
    private String groomMotherName; //신랑 어머님 성함

    @Column(name = "bride_father_name")
    private String brideFatherName; //신부 아버지 성함

    @Column(name = "bride_mother_name")
    private String brideMotherName; //신부 어머님 성함

    @Column(name = "wedding_date")
    private LocalDateTime weddingDate; // 날짜

    private String location; // 장소 -> 컬럼명이 필드명과 같을 경우에는 @Column 생략가능!!

    @Column(name = "created_at")
    private LocalDateTime createdAt; // 청첩장 만든시간

    @Column(columnDefinition = "TEXT")
    private String message;   // 인사말


    protected Invitation() { //기본생성자 외부에서 마음대로쓰지못하도록 protected 선언
    }

    public Invitation(String groomName, String brideName, String groomFatherName, String groomMotherName, String brideFatherName,
                      String brideMotherName, LocalDateTime weddingDate, String location, String message) {
        this.groomName = groomName;
        this.brideName = brideName;
        this.groomFatherName = groomFatherName;
        this.groomMotherName = groomMotherName;
        this.brideFatherName= brideFatherName;
        this.brideMotherName = brideMotherName;
        this.weddingDate = weddingDate;
        this.location = location;
        this.createdAt = LocalDateTime.now();
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getGroomName() {
        return groomName;
    }

    public String getBrideName() {
        return brideName;
    }

    public String getGroomFatherName() {
        return groomFatherName;
    }

    public String getGroomMotherName() {
        return groomMotherName;
    }

    public String getBrideFatherName() {
        return brideFatherName;
    }

    public String getBrideMotherName() {
        return brideMotherName;
    }

    public LocalDateTime getWeddingDate() {
        return weddingDate;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getMessage() {
        return message;
    }

    //관리자페이지 수정기능
    public void change(String groomName, String brideName, LocalDateTime weddingDate, String location, String message) {
        this.groomName = groomName;
        this.brideName = brideName;
        this.weddingDate = weddingDate;
        this.location = location;
        this.message = message;
    }
}
