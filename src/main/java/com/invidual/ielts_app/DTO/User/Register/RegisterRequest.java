package com.invidual.ielts_app.DTO.User.Register;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    public String email;
    public String password;
    public String name;
    public String role;

    // getters, setters
}

