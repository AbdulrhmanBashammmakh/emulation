package com.ab.emulation.repository;

import com.ab.emulation.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
    List<Shipment> findByStatus(String status);
    List<Shipment> findByUserId(Long userId);
    List<Shipment> findByProductId(Long productId);
    Shipment findByTrackingNumber(String trackingNumber);
}