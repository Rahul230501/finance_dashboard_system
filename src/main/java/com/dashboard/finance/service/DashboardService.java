package com.dashboard.finance.service;
import com.dashboard.finance.dto.DashboardSummaryDto;
import com.dashboard.finance.dto.MonthlyTrendDto;
import com.dashboard.finance.dto.RecentActivityDto;
import com.dashboard.finance.model.Category;
import com.dashboard.finance.model.TransactionType;
import com.dashboard.finance.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository repository;

    public DashboardSummaryDto getSummary() {
        BigDecimal income = repository.sumByType(TransactionType.INCOME);
        BigDecimal expense = repository.sumByType(TransactionType.EXPENSE);

        Map<String, BigDecimal> categoryTotals = repository.getCategoryWiseTotals()
                .stream()
                .collect(Collectors.toMap(
                        row -> row[0].toString(),
                        row -> (BigDecimal) row[1]
                ));

        List<RecentActivityDto> recent = repository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(record -> RecentActivityDto.builder()
                        .amount(record.getAmount())
                        .category(record.getCategory().name())
                        .type(record.getType().name())
                        .date(record.getDate())
                        .build())
                .toList();

        List<MonthlyTrendDto> trends = repository.getMonthlyTrend()
                .stream()
                .map(row -> new MonthlyTrendDto(
                        (Integer) row[0],
                        ((Number) row[1]).doubleValue()
                ))
                .toList();

        return DashboardSummaryDto.builder()
                .totalIncome(income)
                .totalExpense(expense)
                .netBalance(income.subtract(expense))
                .categoryTotals(categoryTotals)
                .recentActivities(recent)
                .monthlyTrends(trends)
                .build();
    }
}
