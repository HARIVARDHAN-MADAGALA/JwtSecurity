package com.example.jwtsecurity.user.service;

import com.example.jwtsecurity.user.dto.UserRequestDto;
import com.example.jwtsecurity.user.entity.User;
import com.example.jwtsecurity.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(UserRequestDto dto) {
        return userRepository.save(new User(dto.getName(), dto.getAge(), dto.getCity()));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User updateUser(Long id, UserRequestDto dto) {
        User user = getUserById(id);
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setCity(dto.getCity());
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
