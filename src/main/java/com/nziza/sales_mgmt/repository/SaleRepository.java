package com.nziza.sales_mgmt.repository;

import com.nziza.sales_mgmt.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    
    @Query("SELECT SUM(s.totalAmount) FROM Sale s WHERE s.saleDate >= :startDate AND s.saleDate < :endDate")
    BigDecimal sumTotalAmountBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(s) FROM Sale s")
    Long countAllSales();
    
    List<Sale> findBySaleDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}
