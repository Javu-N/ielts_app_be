package com.invidual.ielts_app.Service;

import com.invidual.ielts_app.DTO.User.UserProfileResponse;
import com.invidual.ielts_app.Entity.User;
import com.invidual.ielts_app.Mapper.UserMapper;
import com.invidual.ielts_app.Repository.UserRepository;
import com.invidual.ielts_app.Service.User.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;
    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserProfileResponse getUserProfile(String email) {
        // Implementation to fetch user profile by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toResponse(user); // Placeholder return
    }
}
