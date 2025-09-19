package com.ab.emulation.aggregator.service;

import com.ab.emulation.aggregator.dto.*;
import com.ab.emulation.model.Shipment;
import com.ab.emulation.repository.ShipmentRepository;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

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
        Shipment shipment = new Shipment();
        if (request.getPickupContact() != null && !request.getPickupContact().isEmpty()) {
            shipment.setOrigin(request.getPickupContact().get(0).getLocation().getCity());
        }
        if (request.getDropoffContact() != null && request.getDropoffContact().getLocation() != null) {
            shipment.setDestination(request.getDropoffContact().getLocation().getCity());
        }
        shipment.setStatus("CREATED");
        // Save the initial shipment
        shipmentRepository.save(shipment);

        return webClient.post()
                .uri("/shipments")
                .body(Mono.just(request), YouserCreateShipmentDTO.class)
                .retrieve()
                .bodyToMono(CreateShipmentResponse.class)
                .doOnSuccess(response -> {
                    // Update the shipment with the response
                    shipment.setTrackingNumber(response.getReferenceNumber());
                    if (response.getEstimatedDeliveryTime() != null) {
                        shipment.setEstimatedDeliveryDate(java.time.LocalDateTime.parse(response.getEstimatedDeliveryTime(), java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME));
                    }
                    shipment.setLabelUrl(response.getLabel());
                    shipmentRepository.save(shipment);
                });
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
        Shipment shipment = shipmentRepository.findByTrackingNumber(request.getShipmentRef());
        if (shipment != null) {
            shipment.setStatus("CANCELLED");
            shipmentRepository.save(shipment);
            CancelShipmentResponse response = new CancelShipmentResponse();
            response.setShipmentRef(request.getShipmentRef());
            response.setStatus("cancellation_accepted");
            response.setCarrierMessage("Cancellation accepted in local database");
            return Mono.just(response);
        }
        return Mono.error(new RuntimeException("Shipment not found"));
    }
}