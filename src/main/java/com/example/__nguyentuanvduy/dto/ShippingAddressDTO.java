package com.example.__nguyentuanvduy.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingAddressDTO {
    private Long id;
    private Long orderId;
    private String fullName;
    private String phone;
    private String address;
    private String city;
    private String district;
    private String ward;
    private String postalCode;
    private String notes;
}
