package com.example.webcafe.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.webcafe.entity.User;
import com.example.webcafe.repository.UserRepository;
@Service
public class AuthService {
    private final UserRepository userRepository;
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public User createUser(User user) {
        return userRepository.save(user);
    }
    public String register(User user) {
        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
        if(existingUser.isPresent()){
            return "Username already exists";
        }
        user.setRole("USER");
        userRepository.save(user);
        return "Register success";
    }
    public String login(User user) {
        Optional<User> dbUser = userRepository.findByUsername(user.getUsername());
        if(dbUser.isPresent() && dbUser.get().getPassword().equals(user.getPassword())){
            return "Login success";
        }
        return "Invalid username or password";
    }
    public User updateUser(Long id, User userDetails) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(userDetails.getUsername());
            existing.setPassword(userDetails.getPassword());
            existing.setEmail(userDetails.getEmail());
            existing.setRole(userDetails.getRole());
            return userRepository.save(existing);
        }
        return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
