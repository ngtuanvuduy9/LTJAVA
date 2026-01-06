package com.example.__nguyentuanvduy.repository;

import com.example.__nguyentuanvduy.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByIsbn(String isbn);

    List<Product> findByIsActive(Boolean isActive);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByAuthorId(Long authorId);

    List<Product> findByPublisherId(Long publisherId);

    List<Product> findByTitleContainingIgnoreCase(String title);
}
