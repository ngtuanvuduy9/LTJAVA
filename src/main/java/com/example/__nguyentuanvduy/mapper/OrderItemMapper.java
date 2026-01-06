package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.OrderItemDTO;
import com.example.__nguyentuanvduy.model.OrderItem;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.model.Product;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper implements EntityMapper<OrderItemDTO, OrderItem> {

    @Override
    public OrderItemDTO toDto(OrderItem entity) {
        if (entity == null) {
            return null;
        }
        return OrderItemDTO.builder()
                .id(entity.getId())
                .orderId(entity.getOrder() != null ? entity.getOrder().getId() : null)
                .productId(entity.getProduct() != null ? entity.getProduct().getId() : null)
                .quantity(entity.getQuantity())
                .price(entity.getPrice())
                .subtotal(entity.getSubtotal())
                .build();
    }

    @Override
    public OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) {
            return null;
        }
        return OrderItem.builder()
                .id(dto.getId())
                .order(dto.getOrderId() != null ? Order.builder().id(dto.getOrderId()).build() : null)
                .product(dto.getProductId() != null ? Product.builder().id(dto.getProductId()).build() : null)
                .quantity(dto.getQuantity())
                .price(dto.getPrice())
                .subtotal(dto.getSubtotal())
                .build();
    }
}
