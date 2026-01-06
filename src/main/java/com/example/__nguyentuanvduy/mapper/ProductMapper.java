package com.example.__nguyentuanvduy.mapper;

import com.example.__nguyentuanvduy.dto.ProductDTO;
import com.example.__nguyentuanvduy.model.Product;
import com.example.__nguyentuanvduy.model.Category;
import com.example.__nguyentuanvduy.model.Author;
import com.example.__nguyentuanvduy.model.Publisher;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements EntityMapper<ProductDTO, Product> {

    @Override
    public ProductDTO toDto(Product entity) {
        if (entity == null) {
            return null;
        }
        return ProductDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .isbn(entity.getIsbn())
                .categoryId(entity.getCategory() != null ? entity.getCategory().getId() : null)
                .authorId(entity.getAuthor() != null ? entity.getAuthor().getId() : null)
                .publisherId(entity.getPublisher() != null ? entity.getPublisher().getId() : null)
                .description(entity.getDescription())
                .price(entity.getPrice())
                .quantity(entity.getQuantity())
                .mainImage(entity.getMainImage())
                .additionalImages(entity.getAdditionalImages())
                .publishedDate(entity.getPublishedDate())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public Product toEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }
        return Product.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .isbn(dto.getIsbn())
                .category(dto.getCategoryId() != null ? Category.builder().id(dto.getCategoryId()).build() : null)
                .author(dto.getAuthorId() != null ? Author.builder().id(dto.getAuthorId()).build() : null)
                .publisher(dto.getPublisherId() != null ? Publisher.builder().id(dto.getPublisherId()).build() : null)
                .description(dto.getDescription())
                .price(dto.getPrice())
                .quantity(dto.getQuantity())
                .mainImage(dto.getMainImage())
                .additionalImages(dto.getAdditionalImages())
                .publishedDate(dto.getPublishedDate())
                .isActive(dto.getIsActive())
                .build();
    }
}
