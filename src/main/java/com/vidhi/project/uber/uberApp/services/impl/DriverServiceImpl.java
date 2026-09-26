package com.vidhi.project.uber.uberApp.services.impl;

import com.vidhi.project.uber.uberApp.dto.DriverDto;
import com.vidhi.project.uber.uberApp.dto.RideDto;
import com.vidhi.project.uber.uberApp.dto.RiderDto;
import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.Ride;
import com.vidhi.project.uber.uberApp.entities.RideRequest;
import com.vidhi.project.uber.uberApp.entities.User;
import com.vidhi.project.uber.uberApp.entities.enums.RideRequestStatus;
import com.vidhi.project.uber.uberApp.entities.enums.RideStatus;
import com.vidhi.project.uber.uberApp.exeptions.ResourceNotFoundException;
import com.vidhi.project.uber.uberApp.repositories.DriverRepository;
import com.vidhi.project.uber.uberApp.repositories.RideRepository;
import com.vidhi.project.uber.uberApp.services.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final RideRequestService rideRequestService;
    private final DriverRepository driverRepository;
    private final RideService rideService;
    private  final ModelMapper mapper;
    private final PaymentService paymentService;
    private final RideRepository rideRepository;
    private final RatingService ratingService;

    @Override
    @Transactional
    public RideDto acceptRide(Long rideRequestId) {
        RideRequest rideRequest=rideRequestService.findRideRequestById(rideRequestId);
        if(!rideRequest.getRideRequestStatus().equals(RideRequestStatus.PENDING)){
            throw new RuntimeException("ride can not be accepted, status is "+ rideRequest.getRideRequestStatus());
        }
        Driver currentDriver=getCurrentDriver();
        if(!currentDriver.getAvailable()){
            throw new RuntimeException("Driver cannot accept ride due to unavailability");
        }
        currentDriver.setAvailable(false);
        Driver savedDriver=driverRepository.save(currentDriver);
        Ride ride=rideService.createNewRide(rideRequest,savedDriver);
        return mapper.map(ride,RideDto.class);
        //rideRequest.setRideRequestStatus(RideRequestStatus.CONFIRMED);

    }

    @Override
    public RideDto cancelRide(Long rideId) {
        Ride ride=rideService.getRideById(rideId);
        Driver driver=getCurrentDriver();

        if(!driver.equals(ride.getDriver())){
            throw new RuntimeException("Driver does not owns this ride!!");
        }

        if(!ride.getRideStatus().equals(RideStatus.CONFIRMED)){
            throw new RuntimeException("Ride cannot be cancelled as it's "+ ride.getRideStatus());
        }
        rideService.updateRideStatus(ride,RideStatus.CANCELLED);
       updateDriverAvailability(ride.getDriver(),true);
        return mapper.map(ride, RideDto.class);

    }

    @Override
    public RideDto startRide(Long rideId,String otp) {
        Ride ride=rideService.getRideById(rideId);
        Driver driver=getCurrentDriver();

        if(!driver.equals(ride.getDriver())){
            throw new RuntimeException("Driver does not owns this ride!!");
        }
        if(!ride.getRideStatus().equals(RideStatus.CONFIRMED)){
            throw new RuntimeException("Ride is not CONFIRMED yet!!");
        }

        if(!otp.equals(ride.getOtp())){
            throw new RuntimeException("Otp is not valid");
        }

        ride.setStartedAt(LocalDateTime.now());
        Ride savedRide=rideService.updateRideStatus(ride,RideStatus.ONGOING);
        paymentService.createNewPayment(savedRide);
        ratingService.createNewRating(savedRide);

        return mapper.map(savedRide, RideDto.class);
    }

    @Override
    @Transactional
    public RideDto endRide(Long rideId) {
        Ride ride=rideService.getRideById(rideId);
        Driver driver=getCurrentDriver();

        if(!driver.equals(ride.getDriver())){
            throw new RuntimeException("Driver does not owns this ride!!");
        }
        if(!ride.getRideStatus().equals(RideStatus.ONGOING)){
            throw new RuntimeException("Ride is not ONGOING, so you cant end it!!");
        }
        ride.setEndedAt(LocalDateTime.now());
        Ride savedRide=rideService.updateRideStatus(ride,RideStatus.ENDED);
        updateDriverAvailability(driver,true);
        paymentService.processPayment(savedRide);

        return mapper.map(savedRide, RideDto.class);



    }

    @Override
    public RiderDto rateRider(Long rideId, Integer rating) {
        Ride ride=rideService.getRideById(rideId);
        Driver driver=getCurrentDriver();
        if(!driver.equals(ride.getDriver())){
            throw new RuntimeException("Driver does not owns this ride so he cannot rate the rider!!");
        }
        if(!ride.getRideStatus().equals(RideStatus.ENDED)){
            throw new RuntimeException("Ride is not ENDED, so you cant rate the rider!!");
        }
        return ratingService.rateRider(ride,rating);

    }

    @Override
    public DriverDto getMyProfile() {
        Driver currentDriver=getCurrentDriver();
        return mapper.map(currentDriver, DriverDto.class);
    }

    @Override
    public Page<RideDto> getAllMyRides(PageRequest pageRequest) {
        Driver currentDriver=getCurrentDriver();
        return rideService.getAllRidesOfDriver(currentDriver, pageRequest).map(
                ride -> mapper.map(ride, RideDto.class)
        );


    }

    @Override
    public Driver getCurrentDriver() {
        User user=(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return driverRepository.findByUser(user).orElseThrow(()-> new ResourceNotFoundException("current driver not found"));
    }

    @Override
    public Driver updateDriverAvailability(Driver driver, boolean available) {

        driver.setAvailable(available);
        return driverRepository.save(driver);
    }

    @Override
    public Driver createNewDriver(Driver driver) {
        return driverRepository.save(driver);
    }
}
