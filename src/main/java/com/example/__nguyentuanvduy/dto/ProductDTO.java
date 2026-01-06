package com.example.__nguyentuanvduy.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;
    private String title;
    private String isbn;
    private Long categoryId;
    private Long authorId;
    private Long publisherId;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private String mainImage;
    private String additionalImages;
    private LocalDateTime publishedDate;
    private Boolean isActive;
}
