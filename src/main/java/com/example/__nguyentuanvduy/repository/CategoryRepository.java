package com.example.__nguyentuanvduy.repository;

import com.example.__nguyentuanvduy.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);

    List<Category> findByIsActive(Boolean isActive);

    List<Category> findByNameContainingIgnoreCase(String keyword);

}
