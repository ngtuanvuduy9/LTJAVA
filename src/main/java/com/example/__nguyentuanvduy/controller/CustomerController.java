package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.CustomerDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerDTO>> createCustomer(@RequestBody CustomerDTO customerDTO) {
        try {
            CustomerDTO createdCustomer = customerService.createCustomer(customerDTO);
            return new ResponseEntity<>(ApiResponse.success(createdCustomer, "Khách hàng đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo khách hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> getAllCustomers() {
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return new ResponseEntity<>(ApiResponse.success(customers, "Lấy danh sách khách hàng thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> getActiveCustomers() {
        List<CustomerDTO> customers = customerService.getActiveCustomers();
        return new ResponseEntity<>(ApiResponse.success(customers, "Lấy danh sách khách hàng hoạt động thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDTO>> getCustomerById(@PathVariable Long id) {
        Optional<CustomerDTO> customer = customerService.getCustomerById(id);
        if (customer.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(customer.get(), "Lấy thông tin khách hàng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Khách hàng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDTO>> updateCustomer(@PathVariable Long id,
            @RequestBody CustomerDTO customerDTO) {
        try {
            CustomerDTO updatedCustomer = customerService.updateCustomer(id, customerDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedCustomer, "Cập nhật khách hàng thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật khách hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa khách hàng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa khách hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<CustomerDTO>> getCustomerByEmail(@PathVariable String email) {
        Optional<CustomerDTO> customer = customerService.getCustomerByEmail(email);
        if (customer.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(customer.get(), "Lấy thông tin khách hàng thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Khách hàng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> searchCustomers(@RequestParam String fullName) {
        List<CustomerDTO> customers = customerService.searchCustomers(fullName);
        return new ResponseEntity<>(ApiResponse.success(customers, "Tìm kiếm khách hàng thành công"), HttpStatus.OK);
    }
}
