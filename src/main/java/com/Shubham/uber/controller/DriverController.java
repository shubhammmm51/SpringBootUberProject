package com.Shubham.uber.controller;

import com.Shubham.uber.dto.RideResponse;
import com.Shubham.uber.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    private final RideService rideService;

    @Autowired
    public DriverController(RideService rideService) {
        this.rideService = rideService;
    }

    // DRIVER - get all REQUESTED rides
    @GetMapping("/rides/requests")
    public ResponseEntity<List<RideResponse>> getPendingRides() {
        List<RideResponse> rides = rideService.getPendingRidesForDrivers();
        return ResponseEntity.ok(rides);
    }

    // DRIVER - accept a ride
    @PostMapping("/rides/{rideId}/accept")
    public ResponseEntity<RideResponse> acceptRide(@PathVariable String rideId) {
        RideResponse response = rideService.acceptRide(rideId);
        return ResponseEntity.ok(response);
    }
}

