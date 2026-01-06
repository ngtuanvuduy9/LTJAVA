package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.ShippingAddressDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.ShippingAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shippingAddresses")
@CrossOrigin(origins = "*")
public class ShippingAddressController {

    @Autowired
    private ShippingAddressService shippingAddressService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShippingAddressDTO>> createShippingAddress(
            @RequestBody ShippingAddressDTO shippingAddressDTO) {
        try {
            ShippingAddressDTO createdAddress = shippingAddressService.createShippingAddress(shippingAddressDTO);
            return new ResponseEntity<>(ApiResponse.success(createdAddress, "Địa chỉ giao hàng đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo địa chỉ giao hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ShippingAddressDTO>>> getAllShippingAddresses() {
        List<ShippingAddressDTO> addresses = shippingAddressService.getAllShippingAddresses();
        return new ResponseEntity<>(ApiResponse.success(addresses, "Lấy danh sách địa chỉ giao hàng thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ShippingAddressDTO>> getShippingAddressById(@PathVariable Long id) {
        Optional<ShippingAddressDTO> address = shippingAddressService.getShippingAddressById(id);
        if (address.isPresent()) {
            return new ResponseEntity<>(
                    ApiResponse.success(address.get(), "Lấy thông tin địa chỉ giao hàng thành công"), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Địa chỉ giao hàng không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ShippingAddressDTO>> updateShippingAddress(@PathVariable Long id,
            @RequestBody ShippingAddressDTO shippingAddressDTO) {
        try {
            ShippingAddressDTO updatedAddress = shippingAddressService.updateShippingAddress(id, shippingAddressDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedAddress, "Cập nhật địa chỉ giao hàng thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật địa chỉ giao hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteShippingAddress(@PathVariable Long id) {
        try {
            shippingAddressService.deleteShippingAddress(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa địa chỉ giao hàng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa địa chỉ giao hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<List<ShippingAddressDTO>>> getShippingAddressesByOrder(
            @PathVariable Long orderId) {
        List<ShippingAddressDTO> addresses = shippingAddressService.getShippingAddressesByOrder(orderId);
        return new ResponseEntity<>(
                ApiResponse.success(addresses, "Lấy danh sách địa chỉ giao hàng theo đơn hàng thành công"),
                HttpStatus.OK);
    }

    @DeleteMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<Void>> deleteAddressesByOrderId(@PathVariable Long orderId) {
        try {
            shippingAddressService.deleteAddressesByOrderId(orderId);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa địa chỉ giao hàng thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa địa chỉ giao hàng", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }
}
