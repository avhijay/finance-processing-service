package com.zorvyn.finance.processing.service;


import com.zorvyn.finance.processing.dto.DashboardResponse;
import com.zorvyn.finance.processing.dto.TransactionResponse;
import com.zorvyn.finance.processing.entity.Transactions;
import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import com.zorvyn.finance.processing.repository.TransactionsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final TransactionsRepository transactionsRepository;
    public DashboardService(TransactionsRepository transactionsRepository){
        this.transactionsRepository=transactionsRepository;
    }

    public DashboardResponse getDashboardSummary(){

        BigDecimal totalIncome = transactionsRepository.sumByType(TransactionType.INCOME);
        BigDecimal totalExpenses = transactionsRepository.sumByType(TransactionType.EXPENSE);
        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        Map<Category , BigDecimal>categoryTotals = new EnumMap<>(Category.class);
        for (Category category:Category.values()){
            BigDecimal total = transactionsRepository.sumByCategory(category);
            categoryTotals.put(category,total);

        }

        List<TransactionResponse> recentTransaction = transactionsRepository.findTop5ByOrderByCreatedAtDesc().stream()
                .map(transaction->mapToTransactionResponse(transaction) ).toList();




        Map<String , BigDecimal> monthlyTrends = transactionsRepository.findAll()
                .stream().filter(transactions -> transactions.getType()==TransactionType.INCOME)
                .collect(Collectors.groupingBy(transactions -> transactions.getDate().getMonth().name(),
                    LinkedHashMap::new,Collectors.reducing(BigDecimal.ZERO,Transactions::getAmount,BigDecimal::add)
                ));




return new DashboardResponse(totalIncome,totalExpenses,netBalance,categoryTotals,recentTransaction,monthlyTrends);


    }

















    private TransactionResponse mapToTransactionResponse(Transactions transactions ){
        return new TransactionResponse(transactions.getId(), transactions.getAmount(),transactions.getType(),transactions.getCategory(),
                transactions.getDate(),transactions.getNotes(),transactions.getCreatedBy().getName(),transactions.getCreatedAt());
    }
}
