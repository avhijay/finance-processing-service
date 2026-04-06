package com.zorvyn.finance.processing.controller;


import com.zorvyn.finance.processing.dto.TransactionRequest;
import com.zorvyn.finance.processing.dto.TransactionResponse;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import com.zorvyn.finance.processing.service.TransactionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private static  final Logger log = LoggerFactory.getLogger(TransactionController.class);

    private final TransactionService transactionService;

    public TransactionController (TransactionService transactionService){
        this.transactionService = transactionService;
    }


    @PostMapping
    public ResponseEntity<TransactionResponse>createTransaction(@RequestBody @Valid TransactionRequest request){
        log.info("Request createTransaction | controller  : received");
        TransactionResponse response = transactionService.createTransaction(request);
        URI location = URI.create  ("/api/transactions/"+response.id());

        return  ResponseEntity.created(location).body(response);
    }


    @GetMapping
    public ResponseEntity<List<TransactionResponse>>getAllTransactions(@RequestParam(required = false)TransactionType type,
                                                                       @RequestParam(required = false)Category category,
                                                                       @RequestParam(required = false)LocalDate from,
                                                                       @RequestParam(required = false) LocalDate to , @RequestParam(defaultValue = "0")
                                                                           int page , @RequestParam(defaultValue = "10")int size


    ){

        log.info("Request get all transactions | controller  : received");
        List<TransactionResponse>responses = transactionService.getAllTransaction(type,category,from,to , page , size);

        return ResponseEntity.ok(responses);


    }


    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse>getTransactionById(@PathVariable Long id ){
        log.info("Request get  transaction by Id | controller  : received");
        TransactionResponse transactionResponse= transactionService.getTransactionById(id);
        return  ResponseEntity.ok(transactionResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransaction(@PathVariable Long id , @RequestBody @Valid TransactionRequest request){
        log.info("Request update transaction | controller  : received");
        TransactionResponse response = transactionService.updateTransaction(id,request);
        return  ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteTransaction(@PathVariable Long id){
        log.info("Request delete transaction | controller  : received");
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();

    }
@GetMapping("/user/{id}")
public ResponseEntity<List<TransactionResponse>>getAllTransactionsByUser(@PathVariable Long id){
    log.info("Request get all transactions by a user  | controller  : received");
        List<TransactionResponse>responses = transactionService.getAllTransactions(id);
        return ResponseEntity.ok(responses);
}
}
