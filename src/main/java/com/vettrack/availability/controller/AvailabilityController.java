package com.vettrack.availability.controller;

import com.vettrack.availability.dto.AvailabilityRequest;
import com.vettrack.availability.dto.AvailabilityResponse;
import com.vettrack.availability.service.AvailabilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    // Constructor injection
    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    /**
     * Endpoint: POST /availability
     * Verifica si un veterinario está disponible en una fecha/hora
     */
    @PostMapping
    public ResponseEntity<AvailabilityResponse> checkAvailability(
            @RequestBody AvailabilityRequest request) {

        AvailabilityResponse response = availabilityService.checkAvailability(request);

        return ResponseEntity.ok(response);
    }
}