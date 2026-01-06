package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.LoginRequest;
import com.example.__nguyentuanvduy.dto.UserDTO;
import com.example.__nguyentuanvduy.dto.UserCreateDTO;
import com.example.__nguyentuanvduy.dto.LoginResponse;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.UserService;
import com.example.__nguyentuanvduy.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@Valid @RequestBody UserCreateDTO userCreateDTO) {
        try {
            if (userService.existsByUsername(userCreateDTO.getUsername())) {
                return new ResponseEntity<>(ApiResponse.error("Tên tài khoản đã tồn tại"), HttpStatus.BAD_REQUEST);
            }
            if (userService.existsByEmail(userCreateDTO.getEmail())) {
                return new ResponseEntity<>(ApiResponse.error("Email đã tồn tại"), HttpStatus.BAD_REQUEST);
            }
            UserDTO createdUser = userService.createUser(userCreateDTO);
            return new ResponseEntity<>(ApiResponse.success(createdUser, "Người dùng đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo người dùng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return new ResponseEntity<>(ApiResponse.success(users, "Lấy danh sách người dùng thành công"), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        Optional<UserDTO> user = userService.getUserById(id);
        if (user.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(user.get(), "Lấy thông tin người dùng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Người dùng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable Long id,
            @Valid @RequestBody UserCreateDTO userCreateDTO) {
        try {
            UserDTO updatedUser = userService.updateUser(id, userCreateDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedUser, "Cập nhật người dùng thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật người dùng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa người dùng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa người dùng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserByUsername(@PathVariable String username) {
        Optional<UserDTO> user = userService.getUserByUsername(username);
        if (user.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(user.get(), "Lấy thông tin người dùng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Người dùng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserByEmail(@PathVariable String email) {
        Optional<UserDTO> user = userService.getUserByEmail(email);
        if (user.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(user.get(), "Lấy thông tin người dùng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Người dùng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        try {
            // dùng method login đã hash mật khẩu
            Optional<UserDTO> userOpt = userService.login(request.getEmail(), request.getPassword());

            if (userOpt.isEmpty()) {
                return new ResponseEntity<>(ApiResponse.error("Email hoặc mật khẩu không đúng"),
                        HttpStatus.UNAUTHORIZED);
            }

            UserDTO user = userOpt.get();
            String token = jwtUtil.generateToken(user.getEmail(), user.getId());

            LoginResponse response = LoginResponse.builder()
                    .token(token)
                    .user(user)
                    .build();

            return new ResponseEntity<>(ApiResponse.success(response, "Đăng nhập thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi đăng nhập", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
