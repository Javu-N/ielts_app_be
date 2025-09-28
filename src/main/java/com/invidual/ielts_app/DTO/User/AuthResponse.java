package com.invidual.ielts_app.DTO.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthResponse {
    public String token;
    public String email;
    public String role;

    public AuthResponse(String token, String email, String role) {
        this.token = token;
        this.email = email;
        this.role = role;
    }
}
