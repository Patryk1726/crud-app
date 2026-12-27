package com.Patryk1716.service;

import com.Patryk1716.dto.CreateUserRequest;
import com.Patryk1716.dto.UserResponse;
import com.Patryk1716.model.User;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UserMapper {

    public static UserResponse toResponse(User user){
        return new UserResponse(user.getEmail(), user.getUsername());
    }

    public static User toEntity(CreateUserRequest request){
        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        return user;
    }

}
