package com.zorvyn.finance.processing.service;

import com.zorvyn.finance.processing.dto.TransactionRequest;
import com.zorvyn.finance.processing.dto.TransactionResponse;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;

import java.time.LocalDate;
import java.util.List;

public interface TransactionService {


public TransactionResponse createTransaction (TransactionRequest request);

public List<TransactionResponse> getAllTransaction(TransactionType type ,
                                                   Category category , LocalDate from , LocalDate to , int page , int size  );

public TransactionResponse getTransactionById(Long id );

public TransactionResponse updateTransaction(Long id , TransactionRequest request);

public void deleteTransaction(Long id);

public List<TransactionResponse>getAllTransactions(Long userId);

}
