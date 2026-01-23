package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.UserCreateDTO;
import com.example.__nguyentuanvduy.dto.UserDTO;
import com.example.__nguyentuanvduy.mapper.UserMapper;
import com.example.__nguyentuanvduy.model.User;
import com.example.__nguyentuanvduy.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    // ================== TEST CREATE USER ==================
    @Test
    void createUser_success() {

        UserCreateDTO dto = UserCreateDTO.builder()
                .username("admin")
                .email("admin@bookstore.com")
                .password("admin123")
                .fullName("Administrator")
                .role("ADMIN")
                .build();

        User userEntity = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();

        User savedUser = User.builder()
                .id(1L)
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(BCrypt.hashpw("admin123", BCrypt.gensalt()))
                .build();

        UserDTO userDTO = UserDTO.builder()
                .id(1L)
                .email(dto.getEmail())
                .username(dto.getUsername())
                .build();

        when(userMapper.toEntity(dto)).thenReturn(userEntity);
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(userMapper.toDto(savedUser)).thenReturn(userDTO);

        UserDTO result = userService.createUser(dto);

        assertNotNull(result);
        assertEquals("admin@bookstore.com", result.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }

    // ================== TEST LOGIN SUCCESS ==================
    @Test
    void login_success() {

        String rawPassword = "admin123";
        String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());

        User user = User.builder()
                .email("admin@bookstore.com")
                .password(hashedPassword)
                .build();

        UserDTO userDTO = UserDTO.builder()
                .email("admin@bookstore.com")
                .build();

        when(userRepository.findByEmail("admin@bookstore.com"))
                .thenReturn(Optional.of(user));
        when(userMapper.toDto(user)).thenReturn(userDTO);

        Optional<UserDTO> result = userService.login("admin@bookstore.com", rawPassword);

        assertTrue(result.isPresent());
    }

    // ================== TEST LOGIN FAIL ==================
    @Test
    void login_fail_wrong_password() {

        User user = User.builder()
                .email("admin@bookstore.com")
                .password(BCrypt.hashpw("123456", BCrypt.gensalt()))
                .build();

        when(userRepository.findByEmail("admin@bookstore.com"))
                .thenReturn(Optional.of(user));

        Optional<UserDTO> result = userService.login("admin@bookstore.com", "admin123");

        assertTrue(result.isEmpty());
    }

    // ================== TEST GET ALL USERS ==================
    @Test
    void getAllUsers_success() {

        User user = User.builder().username("admin").build();
        UserDTO dto = UserDTO.builder().username("admin").build();

        when(userRepository.findAll()).thenReturn(List.of(user));
        when(userMapper.toDto(user)).thenReturn(dto);

        List<UserDTO> users = userService.getAllUsers();

        assertEquals(1, users.size());
    }

    // ================== TEST EXISTS BY EMAIL ==================
    @Test
    void existsByEmail_true() {
        when(userRepository.existsByEmail("admin@bookstore.com"))
                .thenReturn(true);

        assertTrue(userService.existsByEmail("admin@bookstore.com"));
    }
}
