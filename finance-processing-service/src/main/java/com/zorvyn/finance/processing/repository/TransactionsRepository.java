package com.zorvyn.finance.processing.repository;

import com.zorvyn.finance.processing.entity.Transactions;
import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;
import java.util.List;

public interface TransactionsRepository extends JpaRepository<Transactions , Long> {
    List<Transactions>findByCreatedBy(Users user);

    List<Transactions>findByType(TransactionType type);

    List<Transactions>findByCategory(Category category);
    List<Transactions>findByDateBetween(LocalDate from , LocalDate to);
    List<Transactions>findByTypeAndCategory(Transactions type , Category category);



    @Query("SELECT t FROM Transactions t "+
            "WHERE (:type IS NULL OR t.type = :type) "+
            "AND (:category IS NULL OR t.category = :category) "+
            "AND (:from IS NULL OR t.date >= :from) "+
            "AND (:to IS NULL OR t.date <= :to)")

    List<Transactions>findWithFilters(
            @Param("type") TransactionType type,
            @Param("category") Category category,
            @Param("from")LocalDate from ,
            @Param("to")LocalDate to);






}
