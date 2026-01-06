package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.ProductDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody ProductDTO productDTO) {
        try {
            ProductDTO createdProduct = productService.createProduct(productDTO);
            return new ResponseEntity<>(ApiResponse.success(createdProduct, "Sách đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo sách", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        return new ResponseEntity<>(ApiResponse.success(products, "Lấy danh sách sách thành công"), HttpStatus.OK);
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getActiveProducts() {
        List<ProductDTO> products = productService.getActiveProducts();
        return new ResponseEntity<>(ApiResponse.success(products, "Lấy danh sách sách hoạt động thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductById(@PathVariable Long id) {
        Optional<ProductDTO> product = productService.getProductById(id);
        if (product.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(product.get(), "Lấy thông tin sách thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Sách không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(@PathVariable Long id,
            @RequestBody ProductDTO productDTO) {
        try {
            ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedProduct, "Cập nhật sách thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật sách", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa sách thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa sách", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductByIsbn(@PathVariable String isbn) {
        Optional<ProductDTO> product = productService.getProductByIsbn(isbn);
        if (product.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(product.get(), "Lấy thông tin sách thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Sách không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getProductsByCategory(@PathVariable Long categoryId) {
        List<ProductDTO> products = productService.getProductsByCategory(categoryId);
        return new ResponseEntity<>(ApiResponse.success(products, "Lấy danh sách sách theo danh mục thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getProductsByAuthor(@PathVariable Long authorId) {
        List<ProductDTO> products = productService.getProductsByAuthor(authorId);
        return new ResponseEntity<>(ApiResponse.success(products, "Lấy danh sách sách theo tác giả thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/publisher/{publisherId}")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getProductsByPublisher(@PathVariable Long publisherId) {
        List<ProductDTO> products = productService.getProductsByPublisher(publisherId);
        return new ResponseEntity<>(ApiResponse.success(products, "Lấy danh sách sách theo nhà xuất bản thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> searchProducts(@RequestParam String title) {
        List<ProductDTO> products = productService.searchProducts(title);
        return new ResponseEntity<>(ApiResponse.success(products, "Tìm kiếm sách thành công"), HttpStatus.OK);
    }
}
