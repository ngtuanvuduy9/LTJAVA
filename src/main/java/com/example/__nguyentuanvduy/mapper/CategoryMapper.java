package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.CategoryDTO;
import com.example.__nguyentuanvduy.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper implements EntityMapper<CategoryDTO, Category> {

    @Override
    public CategoryDTO toDto(Category entity) {
        if (entity == null) {
            return null;
        }
        return CategoryDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public Category toEntity(CategoryDTO dto) {
        if (dto == null) {
            return null;
        }
        return Category.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .isActive(dto.getIsActive())
                .build();
    }
}
