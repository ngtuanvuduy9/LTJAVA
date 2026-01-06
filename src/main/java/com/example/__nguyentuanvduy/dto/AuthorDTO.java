package com.example.__nguyentuanvduy.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorDTO {
    private Long id;
    private String name;
    private String biography;
    private Boolean isActive;
}
