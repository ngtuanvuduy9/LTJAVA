package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.CustomerDTO;
import com.example.__nguyentuanvduy.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper implements EntityMapper<CustomerDTO, Customer> {

    @Override
    public CustomerDTO toDto(Customer entity) {
        if (entity == null) {
            return null;
        }
        return CustomerDTO.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }
        return Customer.builder()
                .id(dto.getId())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .isActive(dto.getIsActive())
                .build();
    }
}
