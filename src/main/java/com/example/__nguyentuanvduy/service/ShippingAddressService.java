package com.example.__nguyentuanvduy.service;

import com.example.__nguyentuanvduy.dto.ShippingAddressDTO;
import com.example.__nguyentuanvduy.mapper.ShippingAddressMapper;
import com.example.__nguyentuanvduy.model.Order;
import com.example.__nguyentuanvduy.model.ShippingAddress;
import com.example.__nguyentuanvduy.repository.OrderRepository;
import com.example.__nguyentuanvduy.repository.ShippingAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ShippingAddressService {

    @Autowired
    private ShippingAddressRepository shippingAddressRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ShippingAddressMapper shippingAddressMapper;

    public ShippingAddressDTO createShippingAddress(ShippingAddressDTO shippingAddressDTO) {
        Order order = orderRepository.findById(shippingAddressDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + shippingAddressDTO.getOrderId()));

        ShippingAddress shippingAddress = ShippingAddress.builder()
                .order(order)
                .fullName(shippingAddressDTO.getFullName())
                .phone(shippingAddressDTO.getPhone())
                .address(shippingAddressDTO.getAddress())
                .city(shippingAddressDTO.getCity())
                .district(shippingAddressDTO.getDistrict())
                .ward(shippingAddressDTO.getWard())
                .postalCode(shippingAddressDTO.getPostalCode())
                .notes(shippingAddressDTO.getNotes())
                .build();

        ShippingAddress savedAddress = shippingAddressRepository.save(shippingAddress);
        return shippingAddressMapper.toDto(savedAddress);
    }

    public Optional<ShippingAddressDTO> getShippingAddressById(Long id) {
        return shippingAddressRepository.findById(id).map(shippingAddressMapper::toDto);
    }

    public List<ShippingAddressDTO> getAllShippingAddresses() {
        return shippingAddressRepository.findAll().stream()
                .map(shippingAddressMapper::toDto)
                .collect(Collectors.toList());
    }

    public ShippingAddressDTO updateShippingAddress(Long id, ShippingAddressDTO shippingAddressDTO) {
        ShippingAddress shippingAddress = shippingAddressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ShippingAddress not found with id: " + id));

        Order order = orderRepository.findById(shippingAddressDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + shippingAddressDTO.getOrderId()));

        shippingAddress.setOrder(order);
        shippingAddress.setFullName(shippingAddressDTO.getFullName());
        shippingAddress.setPhone(shippingAddressDTO.getPhone());
        shippingAddress.setAddress(shippingAddressDTO.getAddress());
        shippingAddress.setCity(shippingAddressDTO.getCity());
        shippingAddress.setDistrict(shippingAddressDTO.getDistrict());
        shippingAddress.setWard(shippingAddressDTO.getWard());
        shippingAddress.setPostalCode(shippingAddressDTO.getPostalCode());
        shippingAddress.setNotes(shippingAddressDTO.getNotes());

        ShippingAddress updatedAddress = shippingAddressRepository.save(shippingAddress);
        return shippingAddressMapper.toDto(updatedAddress);
    }

    public void deleteShippingAddress(Long id) {
        shippingAddressRepository.deleteById(id);
    }

    public List<ShippingAddressDTO> getShippingAddressesByOrder(Long orderId) {
        return shippingAddressRepository.findByOrderId(orderId).stream()
                .map(shippingAddressMapper::toDto)
                .collect(Collectors.toList());
    }

    public void deleteAddressesByOrderId(Long orderId) {
        shippingAddressRepository.deleteByOrderId(orderId);
    }
}
