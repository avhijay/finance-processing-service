package com.zorvyn.finance.processing.entity;


import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "name",nullable = false,length = 100)
    private String name;

    @Column(name = "email" , nullable = false,length = 150)
    private String email;

    @Column(name = "password" ,nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role" ,nullable = false ,length = 50)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(name="status",nullable = false )
    private Status status;

    @Column(name = "created_at",nullable = false)
    private LocalDateTime createdAt;


    @PrePersist
    void onCreate(){
        createdAt=LocalDateTime.now();
    }




}
