package com.Patryk1716.service;

import com.Patryk1716.dto.UserRequest;
import com.Patryk1716.dto.UserResponse;
import com.Patryk1716.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "email", target = "email")
    @Mapping(source = "username", target = "username")
    @Mapping(source = "password", target = "password")
    User toEntity(UserRequest request);

    @Mapping(source = "email", target = "email")
    @Mapping(source = "username", target = "username")
    UserResponse toResponse(User user);
}
