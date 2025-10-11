package com.ab.emulation.yusur;

import com.ab.emulation.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/yusur")
@CrossOrigin(origins = "*")
public class YusurController {

    private final YusurEmulatorService yusurEmulatorService;

    public YusurController(YusurEmulatorService yusurEmulatorService) {
        this.yusurEmulatorService = yusurEmulatorService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = yusurEmulatorService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/yusur-login")
    public ResponseEntity<LoginResponseDTO> yusurLogin(@RequestBody YusurLoginRequestDTO loginRequest) {
        LoginResponseDTO response = yusurEmulatorService.yusurLogin(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/send-delivery-notification")
    public ResponseEntity<Map<String, Object>> sendDeliveryNotification(
            @RequestHeader("Authorization") String token,
            @RequestBody DeliveryNotificationDTO notification) {
        Map<String, Object> response = yusurEmulatorService.sendDeliveryNotification(token, notification);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/perform-custom-integration")
    public ResponseEntity<Map<String, Object>> performCustomIntegration(
            @RequestHeader("Authorization") String token,
            @RequestBody Object requestData) {
        Map<String, Object> response = yusurEmulatorService.performCustomIntegration(token, requestData);
        return ResponseEntity.ok(response);
    }
}