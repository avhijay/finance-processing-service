package com.zorvyn.finance.processing.controller;


import com.zorvyn.finance.processing.dto.UserResponse;
import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import com.zorvyn.finance.processing.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private  static  final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse>getUserById(@PathVariable Long id){
        UserResponse response = userService.getUserById(id);
        log.info("Request get user by id : success");
        return ResponseEntity.ok(response);
    }


    @GetMapping
    public ResponseEntity<List<UserResponse>>getAllUsers(){
        List<UserResponse>responses = userService.getAllUsers();
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<UserResponse>updateUsersRole(@PathVariable Long id , @RequestParam Role role){

        UserResponse response = userService.updateUserRole(id,role);
        log.info("Request update users role : success");
        return ResponseEntity.ok(response);

    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<UserResponse>updateUsersStatus(@PathVariable Long id , @RequestParam Status status){

        UserResponse response = userService.updateUserStatus(id,status);
        log.info("Request update users status : success");
        return ResponseEntity.ok(response);

    }

}
