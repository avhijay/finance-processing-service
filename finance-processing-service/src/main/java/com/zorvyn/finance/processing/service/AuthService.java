package com.zorvyn.finance.processing.service;

import com.zorvyn.finance.processing.dto.AuthResponse;
import com.zorvyn.finance.processing.dto.LoginRequest;
import com.zorvyn.finance.processing.dto.RegisterRequest;
import com.zorvyn.finance.processing.dto.UserResponse;
import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import com.zorvyn.finance.processing.exception.AppException;
import com.zorvyn.finance.processing.repository.UsersRepository;
import com.zorvyn.finance.processing.util.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.ZoneId;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthService(UsersRepository usersRepository , PasswordEncoder passwordEncoder , JwtUtil jwtUtil, AuthenticationManager authenticationManager){
        this.usersRepository=usersRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil=jwtUtil;
        this.authenticationManager=authenticationManager;
    }

    public UserResponse register(RegisterRequest request){
       usersRepository.findByEmail(request.email()).ifPresent(error->{
           throw  new AppException("Email already registered" , HttpStatus.CONFLICT);
       });

       Users user  = new Users();
       user.setStatus(Status.ACTIVE);
       user.setEmail(request.email());
       user.setName(request.name());
       user.setRole(Role.VIEWER);
       user.setPassword(passwordEncoder.encode(request.password()));
       usersRepository.save(user);

       log.info("New user registered -{}", user.getEmail());
       return new UserResponse(user.getId(), user.getName(), user.getEmail(),
               user.getRole(),user.getStatus(),
               user.getCreatedAt().atZone(ZoneId.systemDefault()).toLocalDateTime());
    }


public AuthResponse login(LoginRequest request){



        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(),request.password()));




    Users user = usersRepository.findByEmail(request.email()).orElseThrow(()->new UsernameNotFoundException("No account found with the Email"));

log.info("User logged in -{}", user.getEmail());

    String token = jwtUtil.generateToken(user.getEmail(),user.getRole());
    return new AuthResponse(token , user.getEmail(), user.getRole());




}

}
