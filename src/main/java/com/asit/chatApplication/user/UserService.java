package com.asit.chatApplication.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final UserRepository repository;
    private final Map<String, User> connectedUsers = new ConcurrentHashMap<>();

    public UserService(UserRepository userRepository) {
        this.repository = userRepository;
    }

    public void saveUser(User user) {
        user.setStatus(Status.ONLINE);
        connectedUsers.put(user.getNickName(), user);
        repository.save(user);
    }

    public void disconnect(User user) {
        connectedUsers.remove(user.getNickName());
        var storedUser = repository.findById(user.getNickName()).orElse(null);
        if (storedUser != null) {
            storedUser.setStatus(Status.OFFLINE);
            repository.save(storedUser);
        }
    }

    public List<User> findConnectedUsers() {
        return new ArrayList<>(connectedUsers.values());
        //return repository.findAllByStatus(Status.ONLINE);
    }
}
