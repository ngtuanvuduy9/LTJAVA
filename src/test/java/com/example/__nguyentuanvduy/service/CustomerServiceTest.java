package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.CustomerDTO;
import com.example.__nguyentuanvduy.mapper.CustomerMapper;
import com.example.__nguyentuanvduy.model.Customer;
import com.example.__nguyentuanvduy.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerService customerService;

    // ================= CREATE =================
    @Test
    void createCustomer_shouldReturnCustomerDTO() {
        CustomerDTO dto = new CustomerDTO();
        dto.setFullName("Nguyen Van A");

        Customer entity = new Customer();
        entity.setFullName("Nguyen Van A");

        when(customerMapper.toEntity(dto)).thenReturn(entity);
        when(customerRepository.save(entity)).thenReturn(entity);
        when(customerMapper.toDto(entity)).thenReturn(dto);

        CustomerDTO result = customerService.createCustomer(dto);

        assertNotNull(result);
        assertEquals("Nguyen Van A", result.getFullName());
    }

    // ================= GET BY ID =================
    @Test
    void getCustomerById_shouldReturnCustomer() {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setFullName("Tran Thi B");

        CustomerDTO dto = new CustomerDTO();
        dto.setId(1L);
        dto.setFullName("Tran Thi B");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));
        when(customerMapper.toDto(customer))
                .thenReturn(dto);

        Optional<CustomerDTO> result = customerService.getCustomerById(1L);

        assertTrue(result.isPresent());
        assertEquals("Tran Thi B", result.get().getFullName());
    }

    // ================= GET ALL =================
    @Test
    void getAllCustomers_shouldReturnList() {
        when(customerRepository.findAll())
                .thenReturn(List.of(new Customer(), new Customer()));
        when(customerMapper.toDto(any()))
                .thenReturn(new CustomerDTO());

        List<CustomerDTO> result = customerService.getAllCustomers();

        assertEquals(2, result.size());
    }

    // ================= GET ACTIVE =================
    @Test
    void getActiveCustomers_shouldReturnActiveList() {
        Customer active = new Customer();
        active.setIsActive(true);

        when(customerRepository.findByIsActive(true))
                .thenReturn(List.of(active));
        when(customerMapper.toDto(active))
                .thenReturn(new CustomerDTO());

        List<CustomerDTO> result = customerService.getActiveCustomers();

        assertEquals(1, result.size());
    }

    // ================= UPDATE =================
    @Test
    void updateCustomer_shouldUpdateCustomer() {
        Customer customer = new Customer();
        customer.setId(1L);

        CustomerDTO dto = new CustomerDTO();
        dto.setFullName("Updated Name");
        dto.setEmail("updated@email.com");
        dto.setPhone("0123456789");
        dto.setAddress("HCM");
        dto.setIsActive(true);

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));
        when(customerRepository.save(customer))
                .thenReturn(customer);
        when(customerMapper.toDto(customer))
                .thenReturn(dto);

        CustomerDTO result = customerService.updateCustomer(1L, dto);

        assertEquals("Updated Name", result.getFullName());
        assertEquals("updated@email.com", result.getEmail());
    }

    // ================= DELETE =================
    @Test
    void deleteCustomer_shouldCallRepository() {
        doNothing().when(customerRepository).deleteById(1L);

        customerService.deleteCustomer(1L);

        verify(customerRepository, times(1))
                .deleteById(1L);
    }

    // ================= GET BY EMAIL =================
    @Test
    void getCustomerByEmail_shouldReturnCustomer() {
        Customer customer = new Customer();
        customer.setEmail("test@email.com");

        CustomerDTO dto = new CustomerDTO();
        dto.setEmail("test@email.com");

        when(customerRepository.findByEmail("test@email.com"))
                .thenReturn(Optional.of(customer));
        when(customerMapper.toDto(customer))
                .thenReturn(dto);

        Optional<CustomerDTO> result = customerService.getCustomerByEmail("test@email.com");

        assertTrue(result.isPresent());
        assertEquals("test@email.com", result.get().getEmail());
    }

    // ================= SEARCH =================
    @Test
    void searchCustomers_shouldReturnList() {
        Customer customer = new Customer();

        when(customerRepository.findByFullNameContainingIgnoreCase("nguyen"))
                .thenReturn(List.of(customer));
        when(customerMapper.toDto(customer))
                .thenReturn(new CustomerDTO());

        List<CustomerDTO> result = customerService.searchCustomers("nguyen");

        assertEquals(1, result.size());
    }
}
