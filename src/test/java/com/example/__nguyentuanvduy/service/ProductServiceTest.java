package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.ProductDTO;
import com.example.__nguyentuanvduy.mapper.ProductMapper;
import com.example.__nguyentuanvduy.model.*;
import com.example.__nguyentuanvduy.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private PublisherRepository publisherRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    // ================= CREATE PRODUCT =================
    @Test
    void createProduct_success() {

        ProductDTO dto = ProductDTO.builder()
                .title("Java Book")
                .isbn("ISBN001")
                .categoryId(1L)
                .authorId(1L)
                .publisherId(1L)
                .price(BigDecimal.valueOf(100))
                .quantity(10)
                .isActive(true)
                .build();

        Category category = Category.builder().id(1L).build();
        Author author = Author.builder().id(1L).build();
        Publisher publisher = Publisher.builder().id(1L).build();

        Product product = Product.builder().title("Java Book").build();
        Product savedProduct = Product.builder().id(1L).title("Java Book").build();
        ProductDTO resultDTO = ProductDTO.builder().id(1L).title("Java Book").build();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(publisherRepository.findById(1L)).thenReturn(Optional.of(publisher));
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        when(productMapper.toDto(savedProduct)).thenReturn(resultDTO);

        ProductDTO result = productService.createProduct(dto);

        assertNotNull(result);
        assertEquals("Java Book", result.getTitle());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    // ================= GET PRODUCT BY ID =================
    @Test
    void getProductById_success() {

        Product product = Product.builder().id(1L).title("Java").build();
        ProductDTO dto = ProductDTO.builder().id(1L).title("Java").build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productMapper.toDto(product)).thenReturn(dto);

        Optional<ProductDTO> result = productService.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals("Java", result.get().getTitle());
    }

    // ================= GET ALL PRODUCTS =================
    @Test
    void getAllProducts_success() {

        Product product = Product.builder().title("Java").build();
        ProductDTO dto = ProductDTO.builder().title("Java").build();

        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productMapper.toDto(product)).thenReturn(dto);

        List<ProductDTO> products = productService.getAllProducts();

        assertEquals(1, products.size());
    }

    // ================= UPDATE PRODUCT =================
    @Test
    void updateProduct_success() {

        ProductDTO dto = ProductDTO.builder()
                .title("Updated Book")
                .categoryId(1L)
                .authorId(1L)
                .publisherId(1L)
                .build();

        Product product = Product.builder().id(1L).title("Old Book").build();
        Category category = Category.builder().id(1L).build();
        Author author = Author.builder().id(1L).build();
        Publisher publisher = Publisher.builder().id(1L).build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(publisherRepository.findById(1L)).thenReturn(Optional.of(publisher));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(dto);

        ProductDTO result = productService.updateProduct(1L, dto);

        assertEquals("Updated Book", result.getTitle());
    }

    // ================= DELETE PRODUCT =================
    @Test
    void deleteProduct_success() {

        doNothing().when(productRepository).deleteById(1L);

        productService.deleteProduct(1L);

        verify(productRepository, times(1)).deleteById(1L);
    }

    // ================= SEARCH PRODUCT =================
    @Test
    void searchProducts_success() {

        Product product = Product.builder().title("Java").build();
        ProductDTO dto = ProductDTO.builder().title("Java").build();

        when(productRepository.findByTitleContainingIgnoreCase("Java"))
                .thenReturn(List.of(product));
        when(productMapper.toDto(product)).thenReturn(dto);

        List<ProductDTO> results = productService.searchProducts("Java");

        assertEquals(1, results.size());
    }
}
