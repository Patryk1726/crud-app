package com.Patryk1716.service;

import com.Patryk1716.dto.UserRequest;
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

    private final UserMapper mapper;
    private final UserRepository repository;

    public UserResponse create(UserRequest request) {
        User user = mapper.toEntity(request);
        repository.save(user);
        UserResponse response = mapper.toResponse(user);
        return response;
    }

    public UserResponse findOne(Long id) {
        User user = repository.findOne(id).orElseThrow(() -> new UserNotFoundException("User not found."));
        return mapper.toResponse(user);
    }

    public List<UserResponse> findAll(){
        return repository.findAll().stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    public UserResponse update(Long id, UserRequest request) {
        User existing = getOne(id);
        User req = mapper.toEntity(request);
        existing.update(req);
        return mapper.toResponse(existing);
    }

    public void delete(Long id) {
        User user = getOne(id);
        repository.delete(user);
    }

    private User getOne(Long id) {
        return repository.findOne(id).orElseThrow(() -> new UserNotFoundException("User not found."));
    }

}
