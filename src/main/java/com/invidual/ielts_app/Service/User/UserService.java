package com.invidual.ielts_app.Service.User;

import com.invidual.ielts_app.DTO.User.UserProfileResponse;

public interface UserService {
     UserProfileResponse getUserProfile(String email);
}
