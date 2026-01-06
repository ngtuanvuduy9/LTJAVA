package com.example.__nguyentuanvduy.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublisherDTO {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private Boolean isActive;
}
