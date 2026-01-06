package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.ShippingAddressDTO;
import com.example.__nguyentuanvduy.model.ShippingAddress;
import com.example.__nguyentuanvduy.model.Order;
import org.springframework.stereotype.Component;

@Component
public class ShippingAddressMapper implements EntityMapper<ShippingAddressDTO, ShippingAddress> {

    @Override
    public ShippingAddressDTO toDto(ShippingAddress entity) {
        if (entity == null) {
            return null;
        }
        return ShippingAddressDTO.builder()
                .id(entity.getId())
                .orderId(entity.getOrder() != null ? entity.getOrder().getId() : null)
                .fullName(entity.getFullName())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .city(entity.getCity())
                .district(entity.getDistrict())
                .ward(entity.getWard())
                .postalCode(entity.getPostalCode())
                .notes(entity.getNotes())
                .build();
    }

    @Override
    public ShippingAddress toEntity(ShippingAddressDTO dto) {
        if (dto == null) {
            return null;
        }
        return ShippingAddress.builder()
                .id(dto.getId())
                .order(dto.getOrderId() != null ? Order.builder().id(dto.getOrderId()).build() : null)
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .city(dto.getCity())
                .district(dto.getDistrict())
                .ward(dto.getWard())
                .postalCode(dto.getPostalCode())
                .notes(dto.getNotes())
                .build();
    }
}
