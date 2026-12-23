package com.Patryk1716.service;

import com.Patryk1716.dto.UserRequest;
import com.Patryk1716.dto.UserResponse;
import com.Patryk1716.model.User;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static UserResponse toResponse(User user){
        return new UserResponse(user.getEmail(), user.getUsername());
    }

    public static User toEntity(UserRequest request){
        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        return user;
    }

}
