package com.example.__nguyentuanvduy.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private Long id;
    private Long orderId;
    private String paymentMethod;
    private String status;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private String transactionCode;
    private String description;
}
