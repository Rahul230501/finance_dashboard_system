package com.dashboard.finance.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MonthlyTrendDto {
    private Integer month;
    private Double total;
}
