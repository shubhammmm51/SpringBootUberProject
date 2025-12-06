package com.Shubham.uber.controller;

import com.Shubham.uber.dto.CreateRideRequest;
import com.Shubham.uber.dto.RideResponse;
import com.Shubham.uber.service.RideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    @Autowired
    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // USER - Create Ride
    @PostMapping("/rides")
    public ResponseEntity<RideResponse> createRide(@Valid @RequestBody CreateRideRequest request) {
        RideResponse response = rideService.createRide(request);
        return ResponseEntity.ok(response);
    }

    // USER - Get my rides
    @GetMapping("/user/rides")
    public ResponseEntity<List<RideResponse>> getMyRides() {
        List<RideResponse> rides = rideService.getRidesForCurrentUser();
        return ResponseEntity.ok(rides);
    }

    // USER/DRIVER - Complete ride
    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(@PathVariable String rideId) {
        RideResponse response = rideService.completeRide(rideId);
        return ResponseEntity.ok(response);
    }
}
