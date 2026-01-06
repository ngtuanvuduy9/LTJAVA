package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.UserDTO;
import com.example.__nguyentuanvduy.dto.UserCreateDTO;
import com.example.__nguyentuanvduy.mapper.UserMapper;
import com.example.__nguyentuanvduy.model.User;
import com.example.__nguyentuanvduy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    // Tạo user và hash password
    public UserDTO createUser(UserCreateDTO dto) {
        User user = userMapper.toEntity(dto);
        user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt())); // hash password
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    // Login: kiểm tra email + password
    public Optional<UserDTO> login(String email, String rawPassword) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty())
            return Optional.empty();

        User user = userOpt.get();
        if (!BCrypt.checkpw(rawPassword, user.getPassword())) { // kiểm tra password
            return Optional.empty();
        }
        return Optional.of(userMapper.toDto(user));
    }

    public UserDTO updateUser(Long id, UserCreateDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(dto.getUsername());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(BCrypt.hashpw(dto.getPassword(), BCrypt.gensalt())); // hash password mới
        }
        user.setEmail(dto.getEmail());
        user.setFullName(dto.getFullName());
        if (dto.getRole() != null) {
            user.setRole(User.UserRole.valueOf(dto.getRole()));
        }

        User updated = userRepository.save(user);
        return userMapper.toDto(updated);
    }

    // Các hàm khác
    public Optional<UserDTO> getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toDto);
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public Optional<UserDTO> getUserByUsername(String username) {
        return userRepository.findByUsername(username).map(userMapper::toDto);
    }

    public Optional<UserDTO> getUserByEmail(String email) {
        return userRepository.findByEmail(email).map(userMapper::toDto);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
