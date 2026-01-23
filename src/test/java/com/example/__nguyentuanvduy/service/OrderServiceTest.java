package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.OrderDTO;
import com.example.__nguyentuanvduy.mapper.OrderMapper;
import com.example.__nguyentuanvduy.model.Customer;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.repository.CustomerRepository;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderService orderService;

    // ================= CREATE =================
    @Test
    void createOrder_shouldCreateOrderSuccessfully() {
        OrderDTO dto = new OrderDTO();
        dto.setCustomerId(1L);

        Customer customer = new Customer();
        customer.setId(1L);

        Order order = new Order();

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));
        when(orderMapper.toEntity(dto))
                .thenReturn(order);
        when(orderRepository.save(order))
                .thenReturn(order);
        when(orderMapper.toDto(order))
                .thenReturn(dto);

        OrderDTO result = orderService.createOrder(dto);

        assertNotNull(result);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void createOrder_shouldThrowException_whenCustomerIdNull() {
        OrderDTO dto = new OrderDTO();

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> orderService.createOrder(dto));

        assertEquals("Customer ID không được để trống", ex.getMessage());
    }

    // ================= GET ALL =================
    @Test
    void getAllOrders_shouldReturnList() {
        when(orderRepository.findAll())
                .thenReturn(List.of(new Order(), new Order()));
        when(orderMapper.toDto(any()))
                .thenReturn(new OrderDTO());

        List<OrderDTO> result = orderService.getAllOrders();

        assertEquals(2, result.size());
    }

    // ================= GET BY ID =================
    @Test
    void getOrderById_shouldReturnOrder() {
        Order order = new Order();
        OrderDTO dto = new OrderDTO();

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));
        when(orderMapper.toDto(order))
                .thenReturn(dto);

        Optional<OrderDTO> result = orderService.getOrderById(1L);

        assertTrue(result.isPresent());
    }

    // ================= UPDATE =================
    @Test
    void updateOrder_shouldUpdateOrder() {
        Order order = new Order();

        OrderDTO dto = new OrderDTO();
        dto.setStatus("PENDING"); // ✅ enum hợp lệ
        dto.setTotalAmount(BigDecimal.valueOf(500000));
        dto.setShippingMethod("FAST");
        dto.setShippingFee(BigDecimal.valueOf(30000));
        dto.setNotes("Deliver fast");

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));
        when(orderRepository.save(order))
                .thenReturn(order);
        when(orderMapper.toDto(order))
                .thenReturn(dto);

        OrderDTO result = orderService.updateOrder(1L, dto);

        assertEquals("PENDING", result.getStatus());
        assertEquals(BigDecimal.valueOf(500000), result.getTotalAmount());
    }

    // ================= DELETE =================
    @Test
    void deleteOrder_shouldCallRepository() {
        doNothing().when(orderRepository).deleteById(1L);

        orderService.deleteOrder(1L);

        verify(orderRepository, times(1))
                .deleteById(1L);
    }

    // ================= BY CUSTOMER =================
    @Test
    void getOrdersByCustomer_shouldReturnList() {
        when(orderRepository.findByCustomerId(1L))
                .thenReturn(List.of(new Order()));
        when(orderMapper.toDto(any()))
                .thenReturn(new OrderDTO());

        List<OrderDTO> result = orderService.getOrdersByCustomer(1L);

        assertEquals(1, result.size());
    }

    // ================= BY STATUS =================
    @Test
    void getOrdersByStatus_shouldReturnList() {
        when(orderRepository.findByStatus(Order.OrderStatus.PENDING))
                .thenReturn(List.of(new Order()));
        when(orderMapper.toDto(any()))
                .thenReturn(new OrderDTO());

        List<OrderDTO> result = orderService.getOrdersByStatus(Order.OrderStatus.PENDING);

        assertEquals(1, result.size());
    }

    // ================= BY DATE RANGE =================
    @Test
    void getOrdersByDateRange_shouldReturnList() {
        LocalDateTime start = LocalDateTime.now().minusDays(7);
        LocalDateTime end = LocalDateTime.now();

        when(orderRepository.findByOrderDateBetween(start, end))
                .thenReturn(List.of(new Order()));
        when(orderMapper.toDto(any()))
                .thenReturn(new OrderDTO());

        List<OrderDTO> result = orderService.getOrdersByDateRange(start, end);

        assertEquals(1, result.size());
    }
}
