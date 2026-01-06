package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.OrderItemDTO;
import com.example.__nguyentuanvduy.mapper.OrderItemMapper;
import com.example.__nguyentuanvduy.model.Product;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.model.OrderItem;
import com.example.__nguyentuanvduy.repository.ProductRepository;
import com.example.__nguyentuanvduy.repository.OrderItemRepository;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderItemMapper orderItemMapper;

    public OrderItemDTO createOrderItem(OrderItemDTO orderItemDTO) {
        Order order = orderRepository.findById(orderItemDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderItemDTO.getOrderId()));
        Product product = productRepository.findById(orderItemDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + orderItemDTO.getProductId()));

        OrderItem orderItem = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(orderItemDTO.getQuantity())
                .price(orderItemDTO.getPrice())
                .subtotal(orderItemDTO.getSubtotal())
                .build();

        OrderItem savedItem = orderItemRepository.save(orderItem);
        return orderItemMapper.toDto(savedItem);
    }

    public Optional<OrderItemDTO> getOrderItemById(Long id) {
        return orderItemRepository.findById(id).map(orderItemMapper::toDto);
    }

    public List<OrderItemDTO> getAllOrderItems() {
        return orderItemRepository.findAll().stream()
                .map(orderItemMapper::toDto)
                .collect(Collectors.toList());
    }

    public OrderItemDTO updateOrderItem(Long id, OrderItemDTO orderItemDTO) {
        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found with id: " + id));

        Order order = orderRepository.findById(orderItemDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderItemDTO.getOrderId()));
        Product product = productRepository.findById(orderItemDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + orderItemDTO.getProductId()));

        orderItem.setOrder(order);
        orderItem.setProduct(product);
        orderItem.setQuantity(orderItemDTO.getQuantity());
        orderItem.setPrice(orderItemDTO.getPrice());
        orderItem.setSubtotal(orderItemDTO.getSubtotal());

        OrderItem updatedItem = orderItemRepository.save(orderItem);
        return orderItemMapper.toDto(updatedItem);
    }

    public void deleteOrderItem(Long id) {
        orderItemRepository.deleteById(id);
    }

    public List<OrderItemDTO> getOrderItemsByOrder(Long orderId) {
        return orderItemRepository.findByOrderId(orderId).stream()
                .map(orderItemMapper::toDto)
                .collect(Collectors.toList());
    }

    public void deleteOrderItemsByOrderId(Long orderId) {
        orderItemRepository.deleteByOrderId(orderId);
    }
}
