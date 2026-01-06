package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.PublisherDTO;
import com.example.__nguyentuanvduy.model.Publisher;
import org.springframework.stereotype.Component;

@Component
public class PublisherMapper implements EntityMapper<PublisherDTO, Publisher> {

    @Override
    public PublisherDTO toDto(Publisher entity) {
        if (entity == null) {
            return null;
        }
        return PublisherDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .address(entity.getAddress())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public Publisher toEntity(PublisherDTO dto) {
        if (dto == null) {
            return null;
        }
        return Publisher.builder()
                .id(dto.getId())
                .name(dto.getName())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .isActive(dto.getIsActive())
                .build();
    }
}
