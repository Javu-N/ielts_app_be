package com.invidual.ielts_app.DTO.User;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserProfileResponse {
    private String email;
    private String phone;
    private String socialId;
    private String role; // student | teacher | admin
    private String name;
    private String currentLevel;
    private Integer targetScore;
    private LocalDateTime profileCreatedAt = LocalDateTime.now();

    public UserProfileResponse(String email, String phone, String socialId, String role, String name, String currentLevel, Integer targetScore, LocalDateTime profileCreatedAt) {
        this.email = email;
        this.phone = phone;
        this.socialId = socialId;
        this.role = role;
        this.name = name;
        this.currentLevel = currentLevel;
        this.targetScore = targetScore;
        this.profileCreatedAt = profileCreatedAt;
    }
}
