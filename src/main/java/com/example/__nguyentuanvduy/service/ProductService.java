package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.ProductDTO;
import com.example.__nguyentuanvduy.mapper.ProductMapper;
import com.example.__nguyentuanvduy.model.Product;
import com.example.__nguyentuanvduy.model.Category;
import com.example.__nguyentuanvduy.model.Author;
import com.example.__nguyentuanvduy.model.Publisher;
import com.example.__nguyentuanvduy.repository.ProductRepository;
import com.example.__nguyentuanvduy.repository.CategoryRepository;
import com.example.__nguyentuanvduy.repository.AuthorRepository;
import com.example.__nguyentuanvduy.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

        @Autowired
        private ProductRepository productRepository;

        @Autowired
        private CategoryRepository categoryRepository;

        @Autowired
        private AuthorRepository authorRepository;

        @Autowired
        private PublisherRepository publisherRepository;

        @Autowired
        private ProductMapper productMapper;

        public ProductDTO createProduct(ProductDTO productDTO) {
                Category category = categoryRepository.findById(productDTO.getCategoryId())
                                .orElseThrow(() -> new RuntimeException("Category not found"));
                Author author = authorRepository.findById(productDTO.getAuthorId())
                                .orElseThrow(() -> new RuntimeException("Author not found"));
                Publisher publisher = publisherRepository.findById(productDTO.getPublisherId())
                                .orElseThrow(() -> new RuntimeException("Publisher not found"));

                Product product = Product.builder()
                                .title(productDTO.getTitle())
                                .isbn(productDTO.getIsbn())
                                .category(category)
                                .author(author)
                                .publisher(publisher)
                                .description(productDTO.getDescription())
                                .price(productDTO.getPrice())
                                .quantity(productDTO.getQuantity())
                                .mainImage(productDTO.getMainImage())
                                .additionalImages(productDTO.getAdditionalImages())
                                .publishedDate(productDTO.getPublishedDate())
                                .isActive(productDTO.getIsActive())
                                .build();

                Product savedProduct = productRepository.save(product);
                return productMapper.toDto(savedProduct);
        }

        public Optional<ProductDTO> getProductById(Long id) {
                return productRepository.findById(id).map(productMapper::toDto);
        }

        public List<ProductDTO> getAllProducts() {
                return productRepository.findAll().stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }

        public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
                Product product = productRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Product not found"));

                Category category = categoryRepository.findById(productDTO.getCategoryId())
                                .orElseThrow(() -> new RuntimeException("Category not found"));
                Author author = authorRepository.findById(productDTO.getAuthorId())
                                .orElseThrow(() -> new RuntimeException("Author not found"));
                Publisher publisher = publisherRepository.findById(productDTO.getPublisherId())
                                .orElseThrow(() -> new RuntimeException("Publisher not found"));

                product.setTitle(productDTO.getTitle());
                product.setIsbn(productDTO.getIsbn());
                product.setCategory(category);
                product.setAuthor(author);
                product.setPublisher(publisher);
                product.setDescription(productDTO.getDescription());
                product.setPrice(productDTO.getPrice());
                product.setQuantity(productDTO.getQuantity());
                product.setMainImage(productDTO.getMainImage());
                product.setAdditionalImages(productDTO.getAdditionalImages());
                product.setPublishedDate(productDTO.getPublishedDate());
                product.setIsActive(productDTO.getIsActive());

                Product updatedProduct = productRepository.save(product);
                return productMapper.toDto(updatedProduct);
        }

        public void deleteProduct(Long id) {
                productRepository.deleteById(id);
        }

        public Optional<ProductDTO> getProductByIsbn(String isbn) {
                return productRepository.findByIsbn(isbn).map(productMapper::toDto);
        }

        public List<ProductDTO> getProductsByCategory(Long categoryId) {
                return productRepository.findByCategoryId(categoryId).stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }

        public List<ProductDTO> getProductsByAuthor(Long authorId) {
                return productRepository.findByAuthorId(authorId).stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }

        public List<ProductDTO> getProductsByPublisher(Long publisherId) {
                return productRepository.findByPublisherId(publisherId).stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }

        public List<ProductDTO> getActiveProducts() {
                return productRepository.findByIsActive(true).stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }

        public List<ProductDTO> searchProducts(String title) {
                return productRepository.findByTitleContainingIgnoreCase(title).stream()
                                .map(productMapper::toDto)
                                .collect(Collectors.toList());
        }
}
