package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.PaymentDTO;
import com.example.__nguyentuanvduy.mapper.PaymentMapper;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.model.Payment;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import com.example.__nguyentuanvduy.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentMapper paymentMapper;

    public PaymentDTO createPayment(PaymentDTO paymentDTO) {
        Order order = orderRepository.findById(paymentDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + paymentDTO.getOrderId()));

        Payment payment = Payment.builder()
                .order(order)
                .paymentMethod(Payment.PaymentMethod.valueOf(paymentDTO.getPaymentMethod()))
                .status(Payment.PaymentStatus.valueOf(paymentDTO.getStatus()))
                .amount(paymentDTO.getAmount())
                .paymentDate(paymentDTO.getPaymentDate() != null ? paymentDTO.getPaymentDate() : LocalDateTime.now())
                .transactionCode(paymentDTO.getTransactionCode())
                .description(paymentDTO.getDescription())
                .build();

        Payment savedPayment = paymentRepository.save(payment);
        return paymentMapper.toDto(savedPayment);
    }

    public Optional<PaymentDTO> getPaymentById(Long id) {
        return paymentRepository.findById(id).map(paymentMapper::toDto);
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(paymentMapper::toDto)
                .collect(Collectors.toList());
    }

    public PaymentDTO updatePayment(Long id, PaymentDTO paymentDTO) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));

        Order order = orderRepository.findById(paymentDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + paymentDTO.getOrderId()));

        payment.setOrder(order);
        payment.setPaymentMethod(Payment.PaymentMethod.valueOf(paymentDTO.getPaymentMethod()));
        payment.setStatus(Payment.PaymentStatus.valueOf(paymentDTO.getStatus()));
        payment.setAmount(paymentDTO.getAmount());
        payment.setPaymentDate(paymentDTO.getPaymentDate() != null ? paymentDTO.getPaymentDate() : LocalDateTime.now());
        payment.setTransactionCode(paymentDTO.getTransactionCode());
        payment.setDescription(paymentDTO.getDescription());

        Payment updatedPayment = paymentRepository.save(payment);
        return paymentMapper.toDto(updatedPayment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    public Optional<PaymentDTO> getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId).map(paymentMapper::toDto);
    }

    public Optional<PaymentDTO> getPaymentByTransactionCode(String transactionCode) {
        return paymentRepository.findByTransactionCode(transactionCode).map(paymentMapper::toDto);
    }

    public List<PaymentDTO> getPaymentsByStatus(Payment.PaymentStatus status) {
        return paymentRepository.findByStatus(status).stream()
                .map(paymentMapper::toDto)
                .collect(Collectors.toList());
    }
}
