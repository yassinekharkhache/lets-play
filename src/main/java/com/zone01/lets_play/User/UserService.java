package com.zone01.lets_play.User;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByEmail(String Email) {
        return userRepository.findByEmail(Email);
    }

    public User getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User AddUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User updateUserField(String id, Map<String, Object> updates) {
        if (updates.containsKey("role")) {
            throw new IllegalArgumentException("Role cannot be updated");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updates.containsKey("name")) {
            user.setName((String) updates.get("name"));
        }
        if (updates.containsKey("email")) {
            user.setEmail((String) updates.get("email"));
        }

        return userRepository.save(user);
    }
}