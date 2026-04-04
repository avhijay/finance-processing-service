package com.zorvyn.finance.processing.repository;

import com.zorvyn.finance.processing.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionsRepository extends JpaRepository<Transactions , Long> {
}
