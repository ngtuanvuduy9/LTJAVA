package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.PublisherDTO;
import com.example.__nguyentuanvduy.mapper.PublisherMapper;
import com.example.__nguyentuanvduy.model.Publisher;
import com.example.__nguyentuanvduy.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    @Autowired
    private PublisherMapper publisherMapper;

    public PublisherDTO createPublisher(PublisherDTO publisherDTO) {
        Publisher publisher = publisherMapper.toEntity(publisherDTO);
        Publisher savedPublisher = publisherRepository.save(publisher);
        return publisherMapper.toDto(savedPublisher);
    }

    public Optional<PublisherDTO> getPublisherById(Long id) {
        return publisherRepository.findById(id).map(publisherMapper::toDto);
    }

    public List<PublisherDTO> getAllPublishers() {
        return publisherRepository.findAll().stream()
                .map(publisherMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<PublisherDTO> getActivePublishers() {
        return publisherRepository.findByIsActive(true).stream()
                .map(publisherMapper::toDto)
                .collect(Collectors.toList());
    }

    public PublisherDTO updatePublisher(Long id, PublisherDTO publisherDTO) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publisher not found"));

        publisher.setName(publisherDTO.getName());
        publisher.setAddress(publisherDTO.getAddress());
        publisher.setPhone(publisherDTO.getPhone());
        publisher.setEmail(publisherDTO.getEmail());
        publisher.setIsActive(publisherDTO.getIsActive());

        Publisher updatedPublisher = publisherRepository.save(publisher);
        return publisherMapper.toDto(updatedPublisher);
    }

    public void deletePublisher(Long id) {
        publisherRepository.deleteById(id);
    }

    public Optional<PublisherDTO> getPublisherByName(String name) {
        return publisherRepository.findByName(name).map(publisherMapper::toDto);
    }
}
