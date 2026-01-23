package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.AuthorDTO;
import com.example.__nguyentuanvduy.mapper.AuthorMapper;
import com.example.__nguyentuanvduy.model.Author;
import com.example.__nguyentuanvduy.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private AuthorMapper authorMapper;

    @InjectMocks
    private AuthorService authorService;

    // ================= CREATE =================
    @Test
    void createAuthor_shouldReturnAuthorDTO() {
        AuthorDTO dto = new AuthorDTO();
        dto.setName("Nguyễn Nhật Ánh");

        Author entity = new Author();
        entity.setName("Nguyễn Nhật Ánh");

        when(authorMapper.toEntity(dto)).thenReturn(entity);
        when(authorRepository.save(entity)).thenReturn(entity);
        when(authorMapper.toDto(entity)).thenReturn(dto);

        AuthorDTO result = authorService.createAuthor(dto);

        assertNotNull(result);
        assertEquals("Nguyễn Nhật Ánh", result.getName());
    }

    // ================= GET BY ID =================
    @Test
    void getAuthorById_shouldReturnAuthor() {
        Author author = new Author();
        author.setId(1L);
        author.setName("Author 1");

        AuthorDTO dto = new AuthorDTO();
        dto.setId(1L);
        dto.setName("Author 1");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorMapper.toDto(author)).thenReturn(dto);

        Optional<AuthorDTO> result = authorService.getAuthorById(1L);

        assertTrue(result.isPresent());
        assertEquals("Author 1", result.get().getName());
    }

    // ================= GET ALL =================
    @Test
    void getAllAuthors_shouldReturnList() {
        Author a1 = new Author();
        Author a2 = new Author();

        when(authorRepository.findAll()).thenReturn(Arrays.asList(a1, a2));
        when(authorMapper.toDto(any())).thenReturn(new AuthorDTO());

        List<AuthorDTO> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
    }

    // ================= UPDATE =================
    @Test
    void updateAuthor_shouldUpdateAuthor() {
        Author author = new Author();
        author.setId(1L);

        AuthorDTO dto = new AuthorDTO();
        dto.setName("Updated Author");
        dto.setBiography("New bio");
        dto.setIsActive(true);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(author)).thenReturn(author);
        when(authorMapper.toDto(author)).thenReturn(dto);

        AuthorDTO result = authorService.updateAuthor(1L, dto);

        assertEquals("Updated Author", result.getName());
    }

    // ================= DELETE =================
    @Test
    void deleteAuthor_shouldCallRepository() {
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteAuthor(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }
}
