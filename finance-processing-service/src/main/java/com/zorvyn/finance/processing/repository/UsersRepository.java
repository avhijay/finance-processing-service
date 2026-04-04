package com.zorvyn.finance.processing.repository;

import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users , Long> {

   Optional< Users> findByEmail(String emailId);
    List< Users> findByRole(Role role);
   List< Users> findByStatus(Status status);

}
