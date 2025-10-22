package com.invidual.ielts_app.Mapper;


import com.invidual.ielts_app.DTO.User.UserProfileResponse;
import com.invidual.ielts_app.Entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserProfileResponse toResponse(User entity);
    User toEntity(UserProfileResponse dto);
}
