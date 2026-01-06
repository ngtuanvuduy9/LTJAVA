package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.PaymentDTO;
import com.example.__nguyentuanvduy.model.Payment;
import com.example.__nguyentuanvduy.model.Order;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper implements EntityMapper<PaymentDTO, Payment> {

    @Override
    public PaymentDTO toDto(Payment entity) {
        if (entity == null) {
            return null;
        }
        return PaymentDTO.builder()
                .id(entity.getId())
                .orderId(entity.getOrder() != null ? entity.getOrder().getId() : null)
                .paymentMethod(entity.getPaymentMethod() != null ? entity.getPaymentMethod().toString() : null)
                .status(entity.getStatus() != null ? entity.getStatus().toString() : null)
                .amount(entity.getAmount())
                .paymentDate(entity.getPaymentDate())
                .transactionCode(entity.getTransactionCode())
                .description(entity.getDescription())
                .build();
    }

    @Override
    public Payment toEntity(PaymentDTO dto) {
        if (dto == null) {
            return null;
        }
        return Payment.builder()
                .id(dto.getId())
                .order(dto.getOrderId() != null ? Order.builder().id(dto.getOrderId()).build() : null)
                .paymentMethod(
                        dto.getPaymentMethod() != null ? Payment.PaymentMethod.valueOf(dto.getPaymentMethod()) : null)
                .status(dto.getStatus() != null ? Payment.PaymentStatus.valueOf(dto.getStatus()) : null)
                .amount(dto.getAmount())
                .paymentDate(dto.getPaymentDate())
                .transactionCode(dto.getTransactionCode())
                .description(dto.getDescription())
                .build();
    }
}
