package com.nziza.sales_mgmt.repository;

import com.nziza.sales_mgmt.entity.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
    
    @Query("SELECT si.product.id, si.product.name, SUM(si.quantity) as totalSold " +
           "FROM SaleItem si " +
           "GROUP BY si.product.id, si.product.name " +
           "ORDER BY totalSold DESC")
    List<Object[]> findBestSellingProducts();
}
