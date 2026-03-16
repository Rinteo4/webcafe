package com.example.webcafe.service;
import java.util.List;
import com.example.webcafe.entity.User;
import com.example.webcafe.repository.UserRepository;
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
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
    public User updateUser(Long id, User userDetails) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(userDetails.getUsername());
            existing.setPassword(userDetails.getPassword());
            existing.setEmail(userDetails.getEmail());
            return userRepository.save(existing);
        }
        return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
