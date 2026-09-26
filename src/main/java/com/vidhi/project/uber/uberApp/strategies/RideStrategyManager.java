package com.vidhi.project.uber.uberApp.strategies;

import com.vidhi.project.uber.uberApp.strategies.impl.DriverMatchingHighestRatedDriverStrategy;
import com.vidhi.project.uber.uberApp.strategies.impl.DriverMatchingNearestDriverStrategy;
import com.vidhi.project.uber.uberApp.strategies.impl.RideFareSurgePricingFareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class RideStrategyManager {

    private final DriverMatchingHighestRatedDriverStrategy driverMatchingHighestRatedDriverStrategy;
    private final DriverMatchingNearestDriverStrategy driverMatchingNearestDriverStrategy;
    private  final RideFareCalculationStrategy rideFareCalculationStrategy;
    private final RideFareSurgePricingFareCalculationStrategy rideFareSurgePricingFareCalculationStrategy;

    public DriverMatchingStrategy driverMatchingStrategy(double riderRating){
        if(riderRating>=4.8)return driverMatchingHighestRatedDriverStrategy;
        else return  driverMatchingNearestDriverStrategy;

    }

    public RideFareCalculationStrategy rideFareCalculationStrategy(){
        //6pm to 9pm

        LocalTime surgeStartTime=LocalTime.of(18,0);
        LocalTime surgeEndTime=LocalTime.of(21,0);
        LocalTime currentTime=LocalTime.now();
        boolean isSurgeTime=currentTime.isAfter(surgeStartTime) && currentTime.isBefore(surgeEndTime);
        if(isSurgeTime)return rideFareSurgePricingFareCalculationStrategy;
        else return rideFareCalculationStrategy;


    }
}
