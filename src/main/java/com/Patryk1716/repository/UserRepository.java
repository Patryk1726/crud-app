package com.Patryk1716.repository;

import com.Patryk1716.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final List<User> users;
    private AtomicLong counter = new AtomicLong(1);

    public User save(User user) {
        user.setId(counter.getAndIncrement());
        users.add(user);
        return user;
    }

    public Optional<User> findOne(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public List<User> findAll() {
        return List.copyOf(users);
    }

    public void delete(User user) {
        users.remove(user);
    }

}
