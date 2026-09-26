package com.vidhi.project.uber.uberApp.services;

import com.vidhi.project.uber.uberApp.dto.DriverDto;
import com.vidhi.project.uber.uberApp.dto.SignUpDto;
import com.vidhi.project.uber.uberApp.dto.UserDto;

public interface AuthService {
    String[] login(String email,String password); //return tokens
    UserDto signup(SignUpDto signUpDto);
    DriverDto onboardNewDriver(Long userId,String vehicleId);

    String refreshToken(String refreshToken);
}
