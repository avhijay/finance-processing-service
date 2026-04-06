package com.zorvyn.finance.processing.service;

import com.zorvyn.finance.processing.dto.TransactionRequest;
import com.zorvyn.finance.processing.dto.TransactionResponse;
import com.zorvyn.finance.processing.entity.Transactions;
import com.zorvyn.finance.processing.entity.Users;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import com.zorvyn.finance.processing.exception.AppException;
import com.zorvyn.finance.processing.exception.TransactionNotFound;
import com.zorvyn.finance.processing.repository.TransactionsRepository;
import com.zorvyn.finance.processing.repository.UsersRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.QPageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{

    private static final Logger log = LoggerFactory.getLogger(TransactionServiceImpl.class);
    private final TransactionsRepository transactionsRepository;
    private final UsersRepository usersRepository;

    public TransactionServiceImpl(TransactionsRepository transactionsRepository , UsersRepository usersRepository){
        this.transactionsRepository=transactionsRepository;
        this.usersRepository=usersRepository;
    }




    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {

        log.info("Request create transaction : received by service ");
        log.debug("Processing users email | processing");
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        log.debug("Processing users email:{} | success",email);

        Transactions transactions = new Transactions();
        transactions.setCreatedBy(usersRepository.findByEmail(email).orElseThrow(()-> new AppException("Invalid emailId", HttpStatus.NOT_FOUND)));
        transactions.setAmount(request.amount());
        transactions.setNotes(request.notes());
        transactions.setCategory(request.category());
        transactions.setDate(request.date());
        transactions.setType(request.type());
        transactionsRepository.save(transactions);
        return mapToTransactionResponse(transactions);

    }

    @Override
    public List<TransactionResponse> getAllTransaction(TransactionType type, Category category, LocalDate from, LocalDate to , int page , int size ) {

        Pageable pageable = PageRequest.of(page, size );
        log.info("Fetching all transactions with the filter  ");

        return transactionsRepository.findWithFilters(type,category,from,to,pageable).stream().map(this::mapToTransactionResponse).toList();

    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
        log.info("Getting Transaction-{}", id);

        Transactions transactions = transactionsRepository.findById(id).orElseThrow(()->new AppException("Transaction does not exist", HttpStatus.NOT_FOUND));

        return mapToTransactionResponse(transactions);
    }

    @Override
    public TransactionResponse updateTransaction(Long id, TransactionRequest request) {
        log.info("Update Transaction request : received");

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Transactions transactions = transactionsRepository.findById(id).orElseThrow(()->new AppException("Transaction does not exist", HttpStatus.NOT_FOUND));
        transactions.setType(request.type());
        transactions.setAmount(request.amount());
        transactions.setCategory(request.category());

        transactions.setNotes(request.notes());

        transactionsRepository.save(transactions);
        return mapToTransactionResponse(transactions);


    }

    @Override
    public void deleteTransaction(Long id) {

        Transactions transactions = transactionsRepository.findById(id).orElseThrow(()->new AppException("Transaction does not exist", HttpStatus.NOT_FOUND));
        transactionsRepository.delete(transactions);

    }

    @Override
    public List<TransactionResponse> getAllTransactions(Long userId) {
       List<Transactions> transactions = transactionsRepository.findByCreatedBy
               (usersRepository.findById(userId).orElseThrow(()->new UsernameNotFoundException("No User found by the id:"+userId)));

       return transactions.stream().map(this::mapToTransactionResponse).toList();
    }


    private TransactionResponse mapToTransactionResponse(Transactions transactions ){
        return new TransactionResponse(transactions.getId(), transactions.getAmount(),transactions.getType(),transactions.getCategory(),
                transactions.getDate(),transactions.getNotes(),transactions.getCreatedBy().getName(),transactions.getCreatedAt());
    }
}
