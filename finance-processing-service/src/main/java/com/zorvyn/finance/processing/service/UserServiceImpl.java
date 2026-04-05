package com.zorvyn.finance.processing.service;

import com.zorvyn.finance.processing.dto.UserResponse;
import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import com.zorvyn.finance.processing.exception.AppException;
import com.zorvyn.finance.processing.repository.UsersRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UsersRepository usersRepository;

    public UserServiceImpl(UsersRepository usersRepository){
        this.usersRepository=usersRepository;
    }


    @Override
    public List<UserResponse> getAllUsers() {
        log.info("Request: get all users : received");

        List<UserResponse> responses = usersRepository.findAll().stream().map(this::userToResponse).toList();


        return responses;

    }

    @Override
    public UserResponse getUserById(Long id) {
        log.info("Request: get User by Id : received");

        Users user = usersRepository.findById(id).orElseThrow(()-> new AppException("User not found with id "+id, HttpStatus.NOT_FOUND));

        return userToResponse(user);

    }

    @Override
    public UserResponse updateUserRole(Long id, Role role) {

        Users user = usersRepository.findById(id).orElseThrow(()-> new AppException("User not found with id "+id, HttpStatus.NOT_FOUND));
        user.setRole(role);
        usersRepository.save(user);
        return userToResponse(user);


    }

    @Override
    public UserResponse updateUserStatus(Long id, Status status) {
        log.info("Request: Update user  Status by  Id : received");

        Users user = usersRepository.findById(id).orElseThrow(()-> new AppException("User not found with id "+id, HttpStatus.NOT_FOUND));
        user.setStatus(status);
        usersRepository.save(user);
        return userToResponse(user);





    }

    private UserResponse userToResponse(Users users){
        return new UserResponse(users.getId(), users.getName(), users.getEmail(),
                users.getRole(),users.getStatus(),users.getCreatedAt().atZone(ZoneId.systemDefault()).toLocalDateTime());
    }

}
