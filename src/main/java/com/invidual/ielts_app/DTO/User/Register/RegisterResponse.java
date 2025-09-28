package com.invidual.ielts_app.DTO.User.Register;


import com.invidual.ielts_app.Entity.User;

public class RegisterResponse {
    private Long id;
    private String email;
    private String phone;
    private String role;
    private String name;
    private String currentLevel;
    private Integer targetScore;

    public RegisterResponse(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.phone = user.getPhone();
        this.role = user.getRole();
        this.name = user.getName();
        this.currentLevel = user.getCurrentLevel();
        this.targetScore = user.getTargetScore();
    }
    // getters
}

