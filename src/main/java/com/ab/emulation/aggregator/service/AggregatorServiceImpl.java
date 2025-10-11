package com.ab.emulation.aggregator.service;

import com.ab.emulation.aggregator.dto.*;
import com.ab.emulation.model.Shipment;
import com.ab.emulation.repository.ShipmentRepository;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class AggregatorServiceImpl implements AggregatorService {

    private final WebClient webClient;
    private final ShipmentRepository shipmentRepository;

    public AggregatorServiceImpl(WebClient.Builder webClientBuilder, @Value("${aggregator.api.base-url}") String baseUrl, ShipmentRepository shipmentRepository) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.shipmentRepository = shipmentRepository;
    }

    @Override
    public Mono<CreateShipmentResponse> createShipment(YouserCreateShipmentDTO request) {
        CreateShipmentResponse response = new CreateShipmentResponse();

        // Generate fake/sample data
        response.setShipmentId(UUID.randomUUID().toString());
        response.setReferenceNumber("REF-" + System.currentTimeMillis());
        response.setEstimatedDeliveryTime(
                OffsetDateTime.now().plusDays(3).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        );
        response.setTrackingUrl("https://tracking.example.com/" + response.getShipmentId());
        response.setLabel("Sample shipping label for " + response.getReferenceNumber());

        // Return as Mono
        return Mono.just(response);
    }


    @Override
    public Mono<ShipmentStatusResponse> getShipmentStatus(String shipmentRef) {
        Shipment shipment = shipmentRepository.findByTrackingNumber(shipmentRef);
        if (shipment != null) {
            ShipmentStatusResponse response = new ShipmentStatusResponse();
            response.setShipmentId(shipment.getId().toString());
            response.setReferenceNumber(shipment.getTrackingNumber());
            response.setStatusCode(shipment.getStatus());
            response.setStatusDescription("Status from local database");
            return Mono.just(response);
        }
        return Mono.empty();
    }

    @Override
    public Mono<LabelResponse> getLabel(String shipmentRef) {
        Shipment shipment = shipmentRepository.findByTrackingNumber(shipmentRef);
        if (shipment != null && shipment.getLabelUrl() != null) {
            LabelResponse response = new LabelResponse();
            response.setLabel(shipment.getLabelUrl());
            return Mono.just(response);
        }
        return Mono.empty();
    }

    @Override
    public Mono<CancelShipmentResponse> cancelShipment(CancelShipmentRequest request) {
//        Shipment shipment = shipmentRepository.findByTrackingNumber(request.getShipmentRef());

//            shipmentRepository.save(shipment);
            CancelShipmentResponse response = new CancelShipmentResponse();
            response.setShipmentRef(request.getShipmentRef());
            response.setStatus("cancellation_accepted");
            response.setCarrierMessage("Cancellation accepted in local database");
            return Mono.just(response);
        }
//        return Mono.error(new RuntimeException("Shipment not found"));

}