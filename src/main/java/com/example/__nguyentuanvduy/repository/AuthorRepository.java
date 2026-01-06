package com.example.__nguyentuanvduy.repository;

import com.example.__nguyentuanvduy.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    List<Author> findByIsActive(Boolean isActive);
}
