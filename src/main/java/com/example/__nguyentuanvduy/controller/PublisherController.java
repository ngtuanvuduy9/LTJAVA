package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.PublisherDTO;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/publishers")
@CrossOrigin(origins = "*")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @PostMapping
    public ResponseEntity<ApiResponse<PublisherDTO>> createPublisher(@RequestBody PublisherDTO publisherDTO) {
        try {
            PublisherDTO createdPublisher = publisherService.createPublisher(publisherDTO);
            return new ResponseEntity<>(ApiResponse.success(createdPublisher, "Nhà xuất bản đã được tạo thành công"),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi tạo nhà xuất bản", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PublisherDTO>>> getAllPublishers() {
        List<PublisherDTO> publishers = publisherService.getAllPublishers();
        return new ResponseEntity<>(ApiResponse.success(publishers, "Lấy danh sách nhà xuất bản thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<PublisherDTO>>> getActivePublishers() {
        List<PublisherDTO> publishers = publisherService.getActivePublishers();
        return new ResponseEntity<>(ApiResponse.success(publishers, "Lấy danh sách nhà xuất bản hoạt động thành công"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PublisherDTO>> getPublisherById(@PathVariable Long id) {
        Optional<PublisherDTO> publisher = publisherService.getPublisherById(id);
        if (publisher.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(publisher.get(), "Lấy thông tin nhà xuất bản thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Nhà xuất bản không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PublisherDTO>> updatePublisher(@PathVariable Long id,
            @RequestBody PublisherDTO publisherDTO) {
        try {
            PublisherDTO updatedPublisher = publisherService.updatePublisher(id, publisherDTO);
            return new ResponseEntity<>(ApiResponse.success(updatedPublisher, "Cập nhật nhà xuất bản thành công"),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi cập nhật nhà xuất bản", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePublisher(@PathVariable Long id) {
        try {
            publisherService.deletePublisher(id);
            return new ResponseEntity<>(ApiResponse.success(null, "Xóa nhà xuất bản thành công"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(ApiResponse.error("Lỗi khi xóa nhà xuất bản", e.getMessage()),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<PublisherDTO>> getPublisherByName(@PathVariable String name) {
        Optional<PublisherDTO> publisher = publisherService.getPublisherByName(name);
        if (publisher.isPresent()) {
            return new ResponseEntity<>(ApiResponse.success(publisher.get(), "Lấy thông tin nhà xuất bản thành công"),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(ApiResponse.error("Nhà xuất bản không tìm thấy"), HttpStatus.NOT_FOUND);
        }
    }
}
