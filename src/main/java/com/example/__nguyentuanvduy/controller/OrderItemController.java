package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.OrderItemDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orderItems")
@CrossOrigin(origins = "*")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderItemDTO>> createOrderItem(@RequestBody OrderItemDTO orderItemDTO) {
        try {
            OrderItemDTO createdOrderItem = orderItemService.createOrderItem(orderItemDTO);
            return new ResponseEntity<>(ApiResponse.success(createdOrderItem, "Mục đơn hàng đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo mục đơn hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderItemDTO>>> getAllOrderItems() {
        List<OrderItemDTO> orderItems = orderItemService.getAllOrderItems();
        return new ResponseEntity<>(ApiResponse.success(orderItems, "Lấy danh sách mục đơn hàng thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderItemDTO>> getOrderItemById(@PathVariable Long id) {
        Optional<OrderItemDTO> orderItem = orderItemService.getOrderItemById(id);
        if (orderItem.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(orderItem.get(), "Lấy thông tin mục đơn hàng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Mục đơn hàng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderItemDTO>> updateOrderItem(@PathVariable Long id,
            @RequestBody OrderItemDTO orderItemDTO) {
        try {
            OrderItemDTO updatedOrderItem = orderItemService.updateOrderItem(id, orderItemDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedOrderItem, "Cập nhật mục đơn hàng thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật mục đơn hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteOrderItem(@PathVariable Long id) {
        try {
            orderItemService.deleteOrderItem(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa mục đơn hàng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa mục đơn hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<List<OrderItemDTO>>> getOrderItemsByOrder(@PathVariable Long orderId) {
        List<OrderItemDTO> orderItems = orderItemService.getOrderItemsByOrder(orderId);
        return new ResponseEntity<>(ApiResponse.success(orderItems, "Lấy danh sách mục đơn hàng thành công"),
                HttpStatus.OK);
    }

    @DeleteMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<Void>> deleteOrderItemsByOrderId(@PathVariable Long orderId) {
        try {
            orderItemService.deleteOrderItemsByOrderId(orderId);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa mục đơn hàng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa mục đơn hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }
}
