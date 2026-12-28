package com.Patryk1716.service;

import com.Patryk1716.dto.CreateUserRequest;
import com.Patryk1716.dto.UserResponse;
import com.Patryk1716.error.UserNotFoundException;
import com.Patryk1716.model.User;
import com.Patryk1716.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public UserResponse create(CreateUserRequest request) {
        User user = UserMapper.toEntity(request);
        repository.save(user);
        UserResponse response = UserMapper.toResponse(user);
        return response;
    }

    public UserResponse findOne(Long id) {
        User user = repository.findOne(id)
                .orElseThrow(() -> new UserNotFoundException("User not found."));
        return UserMapper.toResponse(user);
    }

    public List<UserResponse> findAll(){
        return repository.findAll().stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    public UserResponse update(Long id, CreateUserRequest request) {
        User existing = getOne(id);
        User req = UserMapper.toEntity(request);
        existing.update(req);
        return UserMapper.toResponse(existing);
    }

    public void delete(Long id) {
        User user = getOne(id);
        repository.delete(user);
    }

    private User getOne(Long id) {
        return repository.findOne(id)
                .orElseThrow(() -> new UserNotFoundException("User not found."));
    }

}
