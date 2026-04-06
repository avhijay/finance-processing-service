package com.zorvyn.finance.processing.repository;

import com.zorvyn.finance.processing.entity.Transactions;
import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionsRepository extends JpaRepository<Transactions , Long> {
    List<Transactions>findByCreatedBy(Users user);

    List<Transactions>findByType(TransactionType type);

    List<Transactions>findByCategory(Category category);
    List<Transactions>findByDateBetween(LocalDate from , LocalDate to);
    List<Transactions>findByTypeAndCategory(Transactions type , Category category);


//for Getting transactions by filters
    @Query("SELECT t FROM Transactions t "+
            "WHERE (:type IS NULL OR t.type = :type) "+
            "AND (:category IS NULL OR t.category = :category) "+
            "AND (:from IS NULL OR t.date >= :from) "+
            "AND (:to IS NULL OR t.date <= :to)")

    List<Transactions>findWithFilters(
            @Param("type") TransactionType type,
            @Param("category") Category category,
            @Param("from")LocalDate from ,
            @Param("to")LocalDate to , Pageable pageable);

//for calculating the transactions of a particular type
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transactions t WHERE t.type = :type")
    BigDecimal sumByType(@Param("type") TransactionType type);


    List<Transactions>findTop5ByOrderByCreatedAtDesc();





    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transactions t WHERE t.category = :category")
    BigDecimal sumByCategory(@Param("category") Category category);

}
