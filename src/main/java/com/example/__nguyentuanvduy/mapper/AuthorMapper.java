package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.AuthorDTO;
import com.example.__nguyentuanvduy.model.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper implements EntityMapper<AuthorDTO, Author> {

    @Override
    public AuthorDTO toDto(Author entity) {
        if (entity == null) {
            return null;
        }
        return AuthorDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .biography(entity.getBiography())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public Author toEntity(AuthorDTO dto) {
        if (dto == null) {
            return null;
        }
        return Author.builder()
                .id(dto.getId())
                .name(dto.getName())
                .biography(dto.getBiography())
                .isActive(dto.getIsActive())
                .build();
    }
}
