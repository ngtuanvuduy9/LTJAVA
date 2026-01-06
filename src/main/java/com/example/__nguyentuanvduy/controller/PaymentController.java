package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.PaymentDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.model.Payment;
import com.example.__nguyentuanvduy.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentDTO>> createPayment(@RequestBody PaymentDTO paymentDTO) {
        try {
            PaymentDTO createdPayment = paymentService.createPayment(paymentDTO);
            return new ResponseEntity<>(ApiResponse.success(createdPayment, "Thanh toán đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo thanh toán", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PaymentDTO>>> getAllPayments() {
        List<PaymentDTO> payments = paymentService.getAllPayments();
        return new ResponseEntity<>(ApiResponse.success(payments, "Lấy danh sách thanh toán thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentById(@PathVariable Long id) {
        Optional<PaymentDTO> payment = paymentService.getPaymentById(id);
        if (payment.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(payment.get(), "Lấy thông tin thanh toán thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Thanh toán không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentDTO>> updatePayment(@PathVariable Long id,
            @RequestBody PaymentDTO paymentDTO) {
        try {
            PaymentDTO updatedPayment = paymentService.updatePayment(id, paymentDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedPayment, "Cập nhật thanh toán thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật thanh toán", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePayment(@PathVariable Long id) {
        try {
            paymentService.deletePayment(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa thanh toán thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa thanh toán", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentByOrderId(@PathVariable Long orderId) {
        Optional<PaymentDTO> payment = paymentService.getPaymentByOrderId(orderId);
        if (payment.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(payment.get(), "Lấy thông tin thanh toán thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Thanh toán không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/transaction/{transactionCode}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentByTransactionCode(@PathVariable String transactionCode) {
        Optional<PaymentDTO> payment = paymentService.getPaymentByTransactionCode(transactionCode);
        if (payment.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(payment.get(), "Lấy thông tin thanh toán thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Thanh toán không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<PaymentDTO>>> getPaymentsByStatus(
            @PathVariable Payment.PaymentStatus status) {
        List<PaymentDTO> payments = paymentService.getPaymentsByStatus(status);
        return new ResponseEntity<>(
                ApiResponse.success(payments, "Lấy danh sách thanh toán theo trạng thái thành công"), HttpStatus.OK);
    }
}
