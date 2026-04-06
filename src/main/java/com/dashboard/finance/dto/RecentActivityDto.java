package com.dashboard.finance.dto;


import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecentActivityDto {
    private BigDecimal amount;
    private String category;
    private String type;
    private LocalDate date;
}
