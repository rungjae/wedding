package com.example.wedding.dto;

import java.time.LocalDateTime;

public class InvitationViewDto {
    private String groomName;
    private String brideName;
    private String groomFatherName;
    private String groomMotherName;
    private String brideFatherName;
    private String brideMotherName;
    private LocalDateTime weddingDate;
    private String location;
    private String message;

    public InvitationViewDto(String groomName, String brideName, String groomFatherName, String groomMotherName, String brideFatherName, String brideMotherName, LocalDateTime weddingDate, String location, String message) {
        this.groomName = groomName;
        this.brideName = brideName;
        this.groomFatherName = groomFatherName;
        this.groomMotherName = groomMotherName;
        this.brideFatherName = brideFatherName;
        this.brideMotherName = brideMotherName;
        this.weddingDate = weddingDate;
        this.location = location;
        this.message = message;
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

    public String getMessage() {
        return message;
    }
}
