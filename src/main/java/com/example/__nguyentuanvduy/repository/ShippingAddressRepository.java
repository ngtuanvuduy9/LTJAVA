package com.example.__nguyentuanvduy.repository;

import com.example.__nguyentuanvduy.model.ShippingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShippingAddressRepository extends JpaRepository<ShippingAddress, Long> {
    List<ShippingAddress> findByOrderId(Long orderId);

    void deleteByOrderId(Long orderId);
}
