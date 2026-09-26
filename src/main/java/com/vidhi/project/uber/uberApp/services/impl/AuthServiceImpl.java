package com.vidhi.project.uber.uberApp.services.impl;

import com.vidhi.project.uber.uberApp.dto.DriverDto;
import com.vidhi.project.uber.uberApp.dto.SignUpDto;
import com.vidhi.project.uber.uberApp.dto.UserDto;
import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.User;
import com.vidhi.project.uber.uberApp.entities.enums.Role;
import com.vidhi.project.uber.uberApp.exeptions.ResourceNotFoundException;
import com.vidhi.project.uber.uberApp.exeptions.RuntimeConflictException;
import com.vidhi.project.uber.uberApp.repositories.UserRepository;
import com.vidhi.project.uber.uberApp.security.JWTService;
import com.vidhi.project.uber.uberApp.services.AuthService;
import com.vidhi.project.uber.uberApp.services.DriverService;
import com.vidhi.project.uber.uberApp.services.RiderService;
import com.vidhi.project.uber.uberApp.services.WalletService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

import static com.vidhi.project.uber.uberApp.entities.enums.Role.DRIVER;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final ModelMapper mapper;
    private final UserRepository userRepository;
    private final RiderService riderService;
    private final WalletService walletService;
    private final DriverService driverService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    @Override

    public String[] login(String email, String password) {


        Authentication authentication= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email,password)
        );
        User user= (User) authentication.getPrincipal();
        String accessToken=jwtService.generateAcesssToken(user);
        String refreshToken=jwtService.generateRefreshToken(user);
        return new String[]{accessToken,refreshToken};
    }

    @Override
    @Transactional
    public UserDto signup(SignUpDto signUpDto) {

        User user=userRepository.findByEmail(signUpDto.getEmail()).orElse(null);

        if(user!=null){
            throw new RuntimeException("User already exists with email : " + signUpDto.getEmail());
        }
        User mappedUser=mapper.map(signUpDto,User.class);
        mappedUser.setRoles(Set.of(Role.RIDER));
        mappedUser.setPassword(passwordEncoder.encode(mappedUser.getPassword()));
        User savedUser=userRepository.save(mappedUser);
        riderService.createNewRider(savedUser);
        walletService.createNewWallet(savedUser);
        return mapper.map(savedUser, UserDto.class);
    }

    @Override

    public DriverDto onboardNewDriver(Long userId,String vehicleId) {
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("no user with this id found"));
        if(user.getRoles().contains(DRIVER)) throw new RuntimeConflictException("user is already a driver");
        Driver createDriver= Driver.builder()
                .user(user)
                .rating(0.0)
                .vehicleId(vehicleId)
                .available(true)
                .build();
        user.getRoles().add(DRIVER);
        userRepository.save(user);
        Driver savedDriver=driverService.createNewDriver(createDriver);
        System.out.println(savedDriver);
        return mapper.map(savedDriver, DriverDto.class);

    }

    @Override
    public String refreshToken(String refreshToken) {
        Long userid= jwtService.getUserIdFromToken(refreshToken);
        User user=userRepository.findById(userid).orElseThrow(()->new ResourceNotFoundException("user not found"));
        return jwtService.generateAcesssToken(user);
    }
}
