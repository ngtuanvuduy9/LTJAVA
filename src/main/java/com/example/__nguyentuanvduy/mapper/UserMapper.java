package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.UserDTO;
import com.example.__nguyentuanvduy.dto.UserCreateDTO;
import com.example.__nguyentuanvduy.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements EntityMapper<UserDTO, User> {

    @Override
    public UserDTO toDto(User entity) {
        if (entity == null) {
            return null;
        }
        return UserDTO.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .password(entity.getPassword()) // 🔓 thêm dòng này
                .email(entity.getEmail())
                .fullName(entity.getFullName())
                .role(entity.getRole() != null ? entity.getRole().toString() : null)
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }
        return User.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .role(dto.getRole() != null ? User.UserRole.valueOf(dto.getRole()) : null)
                .isActive(dto.getIsActive())
                .build();
    }

    public User toEntity(UserCreateDTO dto) {
        if (dto == null) {
            return null;
        }
        return User.builder()
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .role(dto.getRole() != null ? User.UserRole.valueOf(dto.getRole()) : User.UserRole.USER)
                .isActive(true)
                .build();
    }
}
