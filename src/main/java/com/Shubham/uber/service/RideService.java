package com.Shubham.uber.service;

import com.Shubham.uber.dto.CreateRideRequest;
import com.Shubham.uber.dto.RideResponse;
import com.Shubham.uber.exception.BadRequestException;
import com.Shubham.uber.exception.NotFoundException;
import com.Shubham.uber.model.Ride;
import com.Shubham.uber.model.User;
import com.Shubham.uber.repository.RideRepository;
import com.Shubham.uber.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    @Autowired
    public RideService(RideRepository rideRepository,
                       UserRepository userRepository) {
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public RideResponse createRide(CreateRideRequest request) {
        User user = getLoggedInUser();

        Ride ride = new Ride();
        ride.setUserId(user.getId());
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setStatus("REQUESTED");
        ride.setCreatedAt(new Date());

        Ride saved = rideRepository.save(ride);
        return toResponse(saved);
    }

    public List<RideResponse> getPendingRidesForDrivers() {
        List<Ride> rides = rideRepository.findByStatus("REQUESTED");
        return rides.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public RideResponse acceptRide(String rideId) {
        User driver = getLoggedInUser();
        if (!"ROLE_DRIVER".equals(driver.getRole())) {
            throw new BadRequestException("Only drivers can accept rides");
        }

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride is not in REQUESTED state");
        }

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");

        Ride saved = rideRepository.save(ride);
        return toResponse(saved);
    }

    public RideResponse completeRide(String rideId) {
        getLoggedInUser(); // Verify user is authenticated

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride is not in ACCEPTED state");
        }

        // Optionally you can restrict who can complete. For now, any logged-in
        // user/driver can do it as per simple spec.
        ride.setStatus("COMPLETED");

        Ride saved = rideRepository.save(ride);
        return toResponse(saved);
    }

    public List<RideResponse> getRidesForCurrentUser() {
        User user = getLoggedInUser();
        List<Ride> rides = rideRepository.findByUserId(user.getId());
        return rides.stream().map(this::toResponse).collect(Collectors.toList());
    }

    private RideResponse toResponse(Ride ride) {
        return new RideResponse(
                ride.getId(),
                ride.getUserId(),
                ride.getDriverId(),
                ride.getPickupLocation(),
                ride.getDropLocation(),
                ride.getStatus(),
                ride.getCreatedAt()
        );
    }
}

