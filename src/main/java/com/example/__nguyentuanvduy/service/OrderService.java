package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.OrderDTO;
import com.example.__nguyentuanvduy.mapper.OrderMapper;
import com.example.__nguyentuanvduy.model.Customer;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.repository.CustomerRepository;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository; // đã có sẵn – không cần viết

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderMapper orderMapper;

    // ================= CREATE =================
    public OrderDTO createOrder(OrderDTO dto) {

        if (dto.getCustomerId() == null) {
            throw new RuntimeException("Customer ID không được để trống");
        }

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Order order = orderMapper.toEntity(dto);
        order.setCustomer(customer);

        // set mặc định
        order.setOrderDate(LocalDateTime.now());
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        if (order.getStatus() == null) {
            order.setStatus(Order.OrderStatus.PENDING);
        }

        if (order.getShippingFee() == null) {
            order.setShippingFee(java.math.BigDecimal.ZERO);
        }

        if (order.getShippingMethod() == null) {
            order.setShippingMethod("STANDARD");
        }

        return orderMapper.toDto(orderRepository.save(order));
    }

    // ================= GET ALL =================
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    // ================= GET BY ID =================
    public Optional<OrderDTO> getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDto);
    }

    // ================= UPDATE =================
    public OrderDTO updateOrder(Long id, OrderDTO dto) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(Order.OrderStatus.valueOf(dto.getStatus()));
        order.setTotalAmount(dto.getTotalAmount());
        order.setShippingMethod(dto.getShippingMethod());
        order.setShippingFee(dto.getShippingFee());
        order.setNotes(dto.getNotes());
        order.setUpdatedAt(LocalDateTime.now());

        return orderMapper.toDto(orderRepository.save(order));
    }

    // ================= DELETE =================
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // ================= BY CUSTOMER =================
    public List<OrderDTO> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId)
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    // ================= BY STATUS =================
    public List<OrderDTO> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status)
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    // ================= BY DATE RANGE =================
    public List<OrderDTO> getOrdersByDateRange(
            LocalDateTime start,
            LocalDateTime end) {
        return orderRepository.findByOrderDateBetween(start, end)
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }
}
