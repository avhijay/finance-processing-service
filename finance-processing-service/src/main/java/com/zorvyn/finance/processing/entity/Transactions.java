package com.zorvyn.finance.processing.entity;

import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "transactions")
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "amount" , nullable = false ,precision = 15 , scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "type" , nullable = false , length = 50)
    private TransactionType type;


    @Enumerated(EnumType.STRING)

    @Column(name = "category" , nullable = false , length = 100)
    private Category category;

    @Column (name = "date" , nullable = false)
     private LocalDate date;

    @Column(name = "notes" , length = 500)
    private String notes;


    @ManyToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by" ,nullable = false)
    private Users createdBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @PrePersist
    void onCreate(){
        createdAt= LocalDateTime.now();
    }

}
