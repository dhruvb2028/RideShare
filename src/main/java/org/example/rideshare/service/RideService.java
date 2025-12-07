package org.example.rideshare.service;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.model.Ride;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.RideRepository;
import org.example.rideshare.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * Service class responsible for managing ride-related business operations.
 * Handles ride booking, assignment, and completion workflows.
 */
@Service
public class RideService {

    private final RideRepository rideRepo;
    private final UserRepository userRepo;

    public RideService(RideRepository rideRepo,
                       UserRepository userRepo) {
        this.rideRepo = rideRepo;
        this.userRepo = userRepo;
    }

    /**
     * Creates a new ride request for a passenger.
     * 
     * @param username Username of the passenger requesting the ride
     * @param request Ride details including pickup and destination
     * @return Newly created ride entity
     */
    public Ride requestRide(String username, CreateRideRequest request) {
        // Fetch passenger profile from database
        User passenger = userRepo.findByUsername(username);

        // Build new ride entity with request details
        Ride newRide = new Ride();
        newRide.setUserId(passenger.getId());
        newRide.setPickupLocation(request.getPickupLocation());
        newRide.setDropLocation(request.getDropLocation());
        newRide.setStatus("REQUESTED");
        newRide.setCreatedAt(new Date());

        // Persist ride to database and return
        return rideRepo.save(newRide);
    }

    /**
     * Retrieves all rides associated with a specific user.
     * 
     * @param username Username to query rides for
     * @return List of rides for the user
     */
    public List<Ride> getMyRides(String username) {
        User currentUser = userRepo.findByUsername(username);
        return rideRepo.findByUserId(currentUser.getId());
    }

    /**
     * Assigns a ride to a driver who accepts the request.
     * 
     * @param driver Username of the accepting driver
     * @param rideId Unique identifier of the ride
     * @return Updated ride with driver assignment, or null if invalid
     */
    public Ride acceptRide(String driver, String rideId) {
        // Retrieve driver profile
        User driverProfile = userRepo.findByUsername(driver);
        
        // Locate the requested ride
        Ride targetRide = rideRepo.findById(rideId).orElse(null);

        // Validate ride exists and is in REQUESTED state
        if (targetRide == null || !"REQUESTED".equals(targetRide.getStatus()))
            return null;

        // Assign driver and update status
        targetRide.setDriverId(driverProfile.getId());
        targetRide.setStatus("ACCEPTED");
        
        return rideRepo.save(targetRide);
    }

    /**
     * Marks a ride as completed by the assigned driver.
     * 
     * @param driver Username of the driver completing the ride
     * @param rideId Unique identifier of the ride
     * @return Updated ride with completed status, or null if unauthorized
     */
    public Ride completeRide(String driver, String rideId) {
        // Fetch driver account details
        User driverAccount = userRepo.findByUsername(driver);
        
        // Find the ride by ID
        Ride activeRide = rideRepo.findById(rideId).orElse(null);

        // Verify ride exists and driver is authorized
        if (activeRide == null || !activeRide.getDriverId().equals(driverAccount.getId()))
            return null;

        // Update ride status to completed
        activeRide.setStatus("COMPLETED");
        
        return rideRepo.save(activeRide);
    }
}
