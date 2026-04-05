package com.zorvyn.finance.processing.service;

import com.zorvyn.finance.processing.dto.UserResponse;
import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;

import java.util.List;

public interface UserService {

    public List<UserResponse>getAllUsers();
    public UserResponse getUserById (Long id);
    public UserResponse updateUserRole(Long id , Role role);
    public UserResponse updateUserStatus(Long id , Status status);


}
