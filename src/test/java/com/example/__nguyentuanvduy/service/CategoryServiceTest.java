package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.CategoryDTO;
import com.example.__nguyentuanvduy.mapper.CategoryMapper;
import com.example.__nguyentuanvduy.model.Category;
import com.example.__nguyentuanvduy.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryService categoryService;

    // ================= CREATE =================
    @Test
    void createCategory_shouldReturnCategoryDTO() {
        CategoryDTO dto = new CategoryDTO();
        dto.setName("Tiểu thuyết");

        Category entity = new Category();
        entity.setName("Tiểu thuyết");

        when(categoryMapper.toEntity(dto)).thenReturn(entity);
        when(categoryRepository.save(entity)).thenReturn(entity);
        when(categoryMapper.toDto(entity)).thenReturn(dto);

        CategoryDTO result = categoryService.createCategory(dto);

        assertNotNull(result);
        assertEquals("Tiểu thuyết", result.getName());
    }

    // ================= GET BY ID =================
    @Test
    void getCategoryById_shouldReturnCategory() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Văn học");

        CategoryDTO dto = new CategoryDTO();
        dto.setId(1L);
        dto.setName("Văn học");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryMapper.toDto(category)).thenReturn(dto);

        Optional<CategoryDTO> result = categoryService.getCategoryById(1L);

        assertTrue(result.isPresent());
        assertEquals("Văn học", result.get().getName());
    }

    // ================= GET ALL =================
    @Test
    void getAllCategories_shouldReturnList() {
        Category c1 = new Category();
        Category c2 = new Category();

        when(categoryRepository.findAll()).thenReturn(Arrays.asList(c1, c2));
        when(categoryMapper.toDto(any())).thenReturn(new CategoryDTO());

        List<CategoryDTO> result = categoryService.getAllCategories();

        assertEquals(2, result.size());
    }

    // ================= GET ACTIVE =================
    @Test
    void getActiveCategories_shouldReturnActiveList() {
        Category active = new Category();
        active.setIsActive(true);

        when(categoryRepository.findByIsActive(true))
                .thenReturn(List.of(active));
        when(categoryMapper.toDto(active))
                .thenReturn(new CategoryDTO());

        List<CategoryDTO> result = categoryService.getActiveCategories();

        assertEquals(1, result.size());
    }

    // ================= UPDATE =================
    @Test
    void updateCategory_shouldUpdateCategory() {
        Category category = new Category();
        category.setId(1L);

        CategoryDTO dto = new CategoryDTO();
        dto.setName("Updated Category");
        dto.setDescription("New desc");
        dto.setIsActive(true);

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.toDto(category)).thenReturn(dto);

        CategoryDTO result = categoryService.updateCategory(1L, dto);

        assertEquals("Updated Category", result.getName());
    }

    // ================= DELETE =================
    @Test
    void deleteCategory_shouldCallRepository() {
        doNothing().when(categoryRepository).deleteById(1L);

        categoryService.deleteCategory(1L);

        verify(categoryRepository, times(1)).deleteById(1L);
    }

    // ================= SEARCH =================
    @Test
    void searchCategories_shouldReturnList() {
        Category category = new Category();

        when(categoryRepository.findByNameContainingIgnoreCase("van"))
                .thenReturn(List.of(category));
        when(categoryMapper.toDto(category))
                .thenReturn(new CategoryDTO());

        List<CategoryDTO> result = categoryService.searchCategories("van");

        assertEquals(1, result.size());
    }

    // ================= GET BY NAME =================
    @Test
    void getCategoryByName_shouldReturnCategory() {
        Category category = new Category();
        category.setName("Thiếu nhi");

        CategoryDTO dto = new CategoryDTO();
        dto.setName("Thiếu nhi");

        when(categoryRepository.findByName("Thiếu nhi"))
                .thenReturn(Optional.of(category));
        when(categoryMapper.toDto(category))
                .thenReturn(dto);

        Optional<CategoryDTO> result = categoryService.getCategoryByName("Thiếu nhi");

        assertTrue(result.isPresent());
        assertEquals("Thiếu nhi", result.get().getName());
    }
}
