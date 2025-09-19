package com.ab.emulation.aggregator.controller;

import com.ab.emulation.aggregator.dto.*;
import com.ab.emulation.aggregator.service.AggregatorService;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/aggregator")
public class AggregatorController {

    private final AggregatorService aggregatorService;
    private final com.ab.emulation.datagen.DataGenerationService dataGenerationService;

    public AggregatorController(AggregatorService aggregatorService, com.ab.emulation.datagen.DataGenerationService dataGenerationService) {
        this.aggregatorService = aggregatorService;
        this.dataGenerationService = dataGenerationService;
    }

    @PostMapping("/shipments")
    public Mono<CreateShipmentResponse> createShipment(@RequestBody YouserCreateShipmentDTO request) {
        return aggregatorService.createShipment(request);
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
}
