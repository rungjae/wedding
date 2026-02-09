package com.example.wedding.dto;

public class InvitationAdminDto {
    private Long id;
    private String groomName;
    private String brideName;
    private String groomFatherName;
    private String groomMotherName;
    private String brideFatherName;
    private String brideMotherName;
    private String weddingDate;
    private String location;
    private String message;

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

    public String getLocation() {
        return location;
    }

    public String getWeddingDate() {
        return weddingDate;
    }

    public String getMessage() {
        return message;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setGroomName(String groomName) {
        this.groomName = groomName;
    }

    public void setBrideName(String brideName) {
        this.brideName = brideName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setWeddingDate(String weddingDate) {
        this.weddingDate = weddingDate;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setGroomFatherName(String groomFatherName) {
        this.groomFatherName = groomFatherName;
    }

    public void setGroomMotherName(String groomMotherName) {
        this.groomMotherName = groomMotherName;
    }

    public void setBrideFatherName(String brideFatherName) {
        this.brideFatherName = brideFatherName;
    }

    public void setBrideMotherName(String brideMotherName) {
        this.brideMotherName = brideMotherName;
    }
}
