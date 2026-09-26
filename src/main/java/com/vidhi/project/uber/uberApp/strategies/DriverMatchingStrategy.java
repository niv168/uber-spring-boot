package com.vidhi.project.uber.uberApp.strategies;

import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.RideRequest;

import java.util.List;

public interface DriverMatchingStrategy {

     List<Driver> findMatchingDrivers(RideRequest rideRequest);
}
