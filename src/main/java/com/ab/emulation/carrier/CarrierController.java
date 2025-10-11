package com.ab.emulation.carrier;

import com.ab.emulation.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/carrier")
@CrossOrigin(origins = "*")
public class CarrierController {

    private final CarrierEmulatorService carrierEmulatorService;

    public CarrierController(CarrierEmulatorService carrierEmulatorService) {
        this.carrierEmulatorService = carrierEmulatorService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = carrierEmulatorService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/create-shipment")
    public ResponseEntity<CreateShipmentResponseDTO> createShipment(@RequestBody CreateShipmentRequestDTO request) {
        CreateShipmentResponseDTO response = carrierEmulatorService.createShipment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-label/{shipmentId}")
    public ResponseEntity<GetLabelResponseDTO> getLabel(@PathVariable String shipmentId) {
        GetLabelResponseDTO response = carrierEmulatorService.getLabel(shipmentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-shipment/{shipmentId}")
    public ResponseEntity<GetShipmentInformationResponseDTO> getShipmentInformation(@PathVariable String shipmentId) {
        GetShipmentInformationResponseDTO response = carrierEmulatorService.getShipmentInformation(shipmentId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/cancel-shipment")
    public ResponseEntity<CancelShipmentResponseDTO> cancelShipment(@RequestBody CancelShipmentRequestDTO request) {
        CancelShipmentResponseDTO response = carrierEmulatorService.cancelShipment(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/send-reminder")
    public ResponseEntity<Map<String, Object>> sendReminder(@RequestBody Object request) {
        Map<String, Object> response = carrierEmulatorService.sendReminder(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/notify-return")
    public ResponseEntity<Map<String, Object>> notifyReturn(@RequestBody Object request) {
        Map<String, Object> response = carrierEmulatorService.notifyReturn(request);
        return ResponseEntity.ok(response);
    }
}