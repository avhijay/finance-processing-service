package com.zorvyn.finance.processing.dto;

import com.zorvyn.finance.processing.enums.Category;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

public record DashboardResponse(

        BigDecimal totalIncome,
        BigDecimal totalExpenses,
        BigDecimal netBalance,
        Map<Category , BigDecimal> categoryTotals,
        List<TransactionResponse>recentTransactions,
        Map<String ,BigDecimal>monthlyTrends



) {
}
