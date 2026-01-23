package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.OrderItemDTO;
import com.example.__nguyentuanvduy.mapper.OrderItemMapper;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.model.OrderItem;
import com.example.__nguyentuanvduy.model.Product;
import com.example.__nguyentuanvduy.repository.OrderItemRepository;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import com.example.__nguyentuanvduy.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderItemServiceTest {

    @InjectMocks
    private OrderItemService orderItemService;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderItemMapper orderItemMapper;

    // ================= CREATE =================
    @Test
    void createOrderItem_success() {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setOrderId(1L);
        dto.setProductId(2L);
        dto.setQuantity(2);
        dto.setPrice(BigDecimal.valueOf(100));
        dto.setSubtotal(BigDecimal.valueOf(200));

        Order order = new Order();
        Product product = new Product();

        OrderItem savedItem = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(2)
                .price(BigDecimal.valueOf(100))
                .subtotal(BigDecimal.valueOf(200))
                .build();

        OrderItemDTO resultDTO = new OrderItemDTO();

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(productRepository.findById(2L)).thenReturn(Optional.of(product));
        when(orderItemRepository.save(any(OrderItem.class))).thenReturn(savedItem);
        when(orderItemMapper.toDto(savedItem)).thenReturn(resultDTO);

        OrderItemDTO result = orderItemService.createOrderItem(dto);

        assertNotNull(result);
        verify(orderItemRepository).save(any(OrderItem.class));
    }

    @Test
    void createOrderItem_orderNotFound_throwException() {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setOrderId(1L);

        when(orderRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> orderItemService.createOrderItem(dto));

        assertTrue(ex.getMessage().contains("Order not found"));
    }

    @Test
    void createOrderItem_productNotFound_throwException() {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setOrderId(1L);
        dto.setProductId(2L);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(new Order()));
        when(productRepository.findById(2L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> orderItemService.createOrderItem(dto));

        assertTrue(ex.getMessage().contains("Product not found"));
    }

    // ================= GET BY ID =================
    @Test
    void getOrderItemById_success() {
        OrderItem item = new OrderItem();
        OrderItemDTO dto = new OrderItemDTO();

        when(orderItemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(orderItemMapper.toDto(item)).thenReturn(dto);

        Optional<OrderItemDTO> result = orderItemService.getOrderItemById(1L);

        assertTrue(result.isPresent());
    }

    // ================= GET ALL =================
    @Test
    void getAllOrderItems_success() {
        when(orderItemRepository.findAll()).thenReturn(List.of(new OrderItem(), new OrderItem()));
        when(orderItemMapper.toDto(any())).thenReturn(new OrderItemDTO());

        List<OrderItemDTO> result = orderItemService.getAllOrderItems();

        assertEquals(2, result.size());
    }

    // ================= UPDATE =================
    @Test
    void updateOrderItem_success() {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setOrderId(1L);
        dto.setProductId(2L);
        dto.setQuantity(3);

        OrderItem item = new OrderItem();

        when(orderItemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(new Order()));
        when(productRepository.findById(2L)).thenReturn(Optional.of(new Product()));
        when(orderItemRepository.save(item)).thenReturn(item);
        when(orderItemMapper.toDto(item)).thenReturn(new OrderItemDTO());

        OrderItemDTO result = orderItemService.updateOrderItem(1L, dto);

        assertNotNull(result);
        verify(orderItemRepository).save(item);
    }

    // ================= DELETE =================
    @Test
    void deleteOrderItem_success() {
        orderItemService.deleteOrderItem(1L);
        verify(orderItemRepository).deleteById(1L);
    }

    // ================= BY ORDER =================
    @Test
    void getOrderItemsByOrder_success() {
        when(orderItemRepository.findByOrderId(1L)).thenReturn(List.of(new OrderItem()));
        when(orderItemMapper.toDto(any())).thenReturn(new OrderItemDTO());

        List<OrderItemDTO> result = orderItemService.getOrderItemsByOrder(1L);

        assertEquals(1, result.size());
    }
}
