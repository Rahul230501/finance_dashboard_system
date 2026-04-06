package com.dashboard.finance.repository;

import com.dashboard.finance.model.Category;
import com.dashboard.finance.model.FinancialRecord;
import com.dashboard.finance.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    // Filter by type
    List<FinancialRecord> findByType(TransactionType type);

    // Filter by category
    List<FinancialRecord> findByCategory(Category category);

    // Filter by date range
    List<FinancialRecord> findByDateBetween(LocalDate startDate, LocalDate endDate);

    // Filter by type and category
    List<FinancialRecord> findByTypeAndCategory(TransactionType type, Category category);

    // Filter by type and date range
    List<FinancialRecord> findByTypeAndDateBetween(TransactionType type, LocalDate startDate, LocalDate endDate);

    // Filter by category and date range
    List<FinancialRecord> findByCategoryAndDateBetween(Category category, LocalDate startDate, LocalDate endDate);

    // Sum by type
    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinancialRecord f WHERE f.type = :type")
    BigDecimal sumByType(@Param("type") TransactionType type);

    // Sum by category
    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinancialRecord f WHERE f.category = :category")
    BigDecimal sumByCategory(@Param("category") Category category);

    @Query("""
       SELECT f.category, SUM(f.amount)
       FROM FinancialRecord f
       GROUP BY f.category
       """)
    List<Object[]> getCategoryWiseTotals();

    @Query("""
       SELECT MONTH(f.date), SUM(f.amount)
       FROM FinancialRecord f
       GROUP BY MONTH(f.date)
       ORDER BY MONTH(f.date)
       """)
    List<Object[]> getMonthlyTrend();

    // Recent records
    List<FinancialRecord> findTop10ByOrderByCreatedAtDesc();

    // Monthly records
    @Query("SELECT f FROM FinancialRecord f WHERE MONTH(f.date) = :month AND YEAR(f.date) = :year")
    List<FinancialRecord> findByMonthAndYear(@Param("month") int month, @Param("year") int year);
}