package com.invidual.ielts_app.Controller;


import com.invidual.ielts_app.Api.ApiResponse;
import com.invidual.ielts_app.DTO.User.UserProfileResponse;
import com.invidual.ielts_app.Service.User.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public Map<String, Object> me(
            Authentication authentication
    ) {
        return Map.of(
                "username", authentication.getName(),
                "message", "JWT is valid"
        );
    }

    @PostMapping("/profile")
    public ApiResponse<UserProfileResponse> getUserProfile(
            Authentication authentication
    ) {
        String email = authentication.getName();
        UserProfileResponse profile = userService.getUserProfile(email);
        return new ApiResponse<>(true, "User profile fetched successfully", profile);
    }
}
