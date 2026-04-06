package com.dashboard.finance.dto;


import lombok.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DashboardSummaryDto {

    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netBalance;

    private Map<String, BigDecimal> categoryTotals;

    private List<RecentActivityDto> recentActivities;

    private List<MonthlyTrendDto> monthlyTrends;
}