package com.vidhi.project.uber.uberApp.services.impl;

import com.vidhi.project.uber.uberApp.entities.RideRequest;
import com.vidhi.project.uber.uberApp.exeptions.ResourceNotFoundException;
import com.vidhi.project.uber.uberApp.repositories.RideRequestRepository;
import com.vidhi.project.uber.uberApp.services.RideRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideRequestServiceImpl implements RideRequestService {

    private final RideRequestRepository rideRequestRepository;
    @Override
    public RideRequest findRideRequestById(Long rideRequestId) {
        return rideRequestRepository.findById(rideRequestId).orElseThrow(()->new ResourceNotFoundException("ride request not found"));
    }

    @Override
    public void update(RideRequest rideRequest) {
       rideRequestRepository.findById(rideRequest.getId())
                .orElseThrow(()-> new ResourceNotFoundException("ride with id not found"));

       rideRequestRepository.save(rideRequest);
    }
}
