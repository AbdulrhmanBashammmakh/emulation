package com.ab.emulation.aggregator.service;

import com.ab.emulation.aggregator.dto.*;
import com.ab.emulation.yousr.YouserCreateShipmentDTO;
import reactor.core.publisher.Mono;

public interface AggregatorService {
    Mono<CreateShipmentResponse> createShipment(YouserCreateShipmentDTO request);
    Mono<ShipmentStatusResponse> getShipmentStatus(String shipmentRef);
    Mono<LabelResponse> getLabel(String shipmentRef);
    Mono<CancelShipmentResponse> cancelShipment(CancelShipmentRequest request);
}
