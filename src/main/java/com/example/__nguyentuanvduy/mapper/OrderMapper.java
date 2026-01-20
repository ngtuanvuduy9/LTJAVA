package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.OrderDTO;
import com.example.__nguyentuanvduy.model.Customer;
import com.example.__nguyentuanvduy.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper implements EntityMapper<OrderDTO, Order> {

    @Override
    public OrderDTO toDto(Order entity) {
        if (entity == null)
            return null;

        return OrderDTO.builder()
                .id(entity.getId())
                .customerId(
                        entity.getCustomer() != null
                                ? entity.getCustomer().getId()
                                : null)
                .orderDate(entity.getOrderDate())
                .status(entity.getStatus().name())
                .totalAmount(entity.getTotalAmount())
                .shippingMethod(entity.getShippingMethod())
                .shippingFee(entity.getShippingFee())
                .notes(entity.getNotes())
                .build();
    }

    @Override
    public Order toEntity(OrderDTO dto) {
        if (dto == null)
            return null;

        return Order.builder()
                .id(dto.getId())
                .customer(
                        dto.getCustomerId() != null
                                ? Customer.builder().id(dto.getCustomerId()).build()
                                : null)
                .status(
                        dto.getStatus() != null
                                ? Order.OrderStatus.valueOf(dto.getStatus())
                                : Order.OrderStatus.PENDING)
                .totalAmount(dto.getTotalAmount())
                .shippingMethod(dto.getShippingMethod())
                .shippingFee(dto.getShippingFee())
                .notes(dto.getNotes())
                .build();
    }
}
