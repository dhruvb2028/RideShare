package org.example.rideshare.controller;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for ride management endpoints.
 * Provides APIs for ride requests, acceptance, and completion.
 */
@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService service;

    public RideController(RideService service) {
        this.service = service;
    }

    /**
     * API endpoint to create a new ride request.
     */
    @PostMapping("/request")
    public ResponseEntity<?> createRide(@RequestBody CreateRideRequest rideRequest,
                                        @RequestHeader("username") String passengerName) {
        Ride createdRide = service.requestRide(passengerName, rideRequest);
        return ResponseEntity.ok(createdRide);
    }

    /**
     * API endpoint to fetch all rides for the current user.
     */
    @GetMapping("/my")
    public ResponseEntity<?> myRides(@RequestHeader("username") String userName) {
        return ResponseEntity.ok(service.getMyRides(userName));
    }

    /**
     * API endpoint for drivers to accept a ride.
     */
    @PostMapping("/accept/{id}")
    public ResponseEntity<?> accept(@PathVariable String id,
                                    @RequestHeader("username") String driverName) {
        Ride acceptedRide = service.acceptRide(driverName, id);
        return ResponseEntity.ok(acceptedRide);
    }

    /**
     * API endpoint for drivers to mark ride as completed.
     */
    @PostMapping("/complete/{id}")
    public ResponseEntity<?> complete(@PathVariable String id,
                                      @RequestHeader("username") String driverName) {
        Ride completedRide = service.completeRide(driverName, id);
        return ResponseEntity.ok(completedRide);
    }
}
