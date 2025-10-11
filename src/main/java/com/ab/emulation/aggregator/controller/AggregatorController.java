package com.ab.emulation.aggregator.controller;

import com.ab.emulation.aggregator.dto.*;
import com.ab.emulation.aggregator.service.AggregatorService;
import com.ab.emulation.service.CarrierWebhookSender;
import com.ab.emulation.service.CarrierWebhookSender.ShipmentStatusWebhookRequest;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/aggregator")
public class AggregatorController {

    private final AggregatorService aggregatorService;
    private final com.ab.emulation.datagen.DataGenerationService dataGenerationService;
    private final CarrierWebhookSender webhookSender;
    public AggregatorController(AggregatorService aggregatorService, com.ab.emulation.datagen.DataGenerationService dataGenerationService, CarrierWebhookSender webhookSender) {
        this.aggregatorService = aggregatorService;
        this.dataGenerationService = dataGenerationService;
        this.webhookSender = webhookSender;
    }

    @PostMapping("/shipments")
    public Mono<CreateShipmentResponse> createShipment(@RequestBody YouserCreateShipmentDTO request) {
        var ss =  aggregatorService.createShipment(request);
        return ss;
    }

    @GetMapping("/shipments/{shipmentRef}")
    public Mono<ShipmentStatusResponse> getShipmentStatus(@PathVariable String shipmentRef) {
        return aggregatorService.getShipmentStatus(shipmentRef);
    }

    @GetMapping("/shipments/{shipmentRef}/label")
    public Mono<LabelResponse> getLabel(@PathVariable String shipmentRef) {
        return aggregatorService.getLabel(shipmentRef);
    }

    @PostMapping("/shipments/cancel")
    public Mono<CancelShipmentResponse> cancelShipment(@RequestBody CancelShipmentRequest request) {
        return aggregatorService.cancelShipment(request);
    }

    @PostMapping("/shipments/generate")
    public Mono<CreateShipmentResponse> generateAndCreateShipment() {
        YouserCreateShipmentDTO request = dataGenerationService.generateRandomYouserCreateShipmentRequest();
        return aggregatorService.createShipment(request);
    }

    @GetMapping("/updateStatus")
    public Mono<CreateShipmentResponse> updateShipment(@RequestParam(required = false) String status, @RequestParam(required = false) String referenceNumber) {
        ShipmentStatusWebhookRequest payload = new ShipmentStatusWebhookRequest();
        payload.setReferenceNumber(referenceNumber);
        payload.setCarrierStatusCode(status != null ? status : "DRIVER_ACCEPTED_ORDER");
        payload.setStatusCode(status != null ? status : "DRIVER_ACCEPTED_ORDER");
        payload.setTimestamp(Instant.now());
        payload.setComment("Package delivered to reception");
        payload.setLatitude(25.276987);
        payload.setLongitude(55.296249);

        // Optional event
        ShipmentStatusWebhookRequest.Event event = new ShipmentStatusWebhookRequest.Event();
        event.setCode("delivered");
        event.setDescription("Delivered successfully");
        event.setTimestamp(Instant.now());
        payload.setEvents(List.of(event));

        boolean success = webhookSender.sendStatusUpdate(
                "http://localhost:8081/webhook/shipment/status",
                "dal-api-key-9f8b7c6d5e",
                "null",
                "dal-hmac-secret-ABC123!@#",
                payload
        );

        return Mono.empty();
    }



}
