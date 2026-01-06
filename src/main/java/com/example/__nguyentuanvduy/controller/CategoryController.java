package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.CategoryDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryDTO>> createCategory(@RequestBody CategoryDTO categoryDTO) {
        try {
            CategoryDTO createdCategory = categoryService.createCategory(categoryDTO);
            return new ResponseEntity<>(ApiResponse.success(createdCategory, "Danh mục đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo danh mục", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getAllCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return new ResponseEntity<>(ApiResponse.success(categories, "Lấy danh sách danh mục thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getActiveCategories() {
        List<CategoryDTO> categories = categoryService.getActiveCategories();
        return new ResponseEntity<>(ApiResponse.success(categories, "Lấy danh sách danh mục hoạt động thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryById(@PathVariable Long id) {
        Optional<CategoryDTO> category = categoryService.getCategoryById(id);
        if (category.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(category.get(), "Lấy thông tin danh mục thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Danh mục không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryDTO>> updateCategory(@PathVariable Long id,
            @RequestBody CategoryDTO categoryDTO) {
        try {
            CategoryDTO updatedCategory = categoryService.updateCategory(id, categoryDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedCategory, "Cập nhật danh mục thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật danh mục", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id) {
        try {
            categoryService.deleteCategory(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa danh mục thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa danh mục", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> searchCategories(@RequestParam String keyword) {
        List<CategoryDTO> categories = categoryService.searchCategories(keyword);
        return new ResponseEntity<>(ApiResponse.success(categories, "Tìm kiếm danh mục thành công"), HttpStatus.OK);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryByName(@PathVariable String name) {
        Optional<CategoryDTO> category = categoryService.getCategoryByName(name);
        if (category.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(category.get(), "Lấy thông tin danh mục thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Danh mục không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }
}
