package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.AuthorDTO;
import com.example.__nguyentuanvduy.mapper.AuthorMapper;
import com.example.__nguyentuanvduy.model.Author;
import com.example.__nguyentuanvduy.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private AuthorMapper authorMapper;

    public AuthorDTO createAuthor(AuthorDTO authorDTO) {
        Author author = authorMapper.toEntity(authorDTO);
        Author savedAuthor = authorRepository.save(author);
        return authorMapper.toDto(savedAuthor);
    }

    public Optional<AuthorDTO> getAuthorById(Long id) {
        return authorRepository.findById(id).map(authorMapper::toDto);
    }

    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(authorMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<AuthorDTO> getActiveAuthors() {
        return authorRepository.findByIsActive(true).stream()
                .map(authorMapper::toDto)
                .collect(Collectors.toList());
    }

    public AuthorDTO updateAuthor(Long id, AuthorDTO authorDTO) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        author.setName(authorDTO.getName());
        author.setBiography(authorDTO.getBiography());
        author.setIsActive(authorDTO.getIsActive());

        Author updatedAuthor = authorRepository.save(author);
        return authorMapper.toDto(updatedAuthor);
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}
