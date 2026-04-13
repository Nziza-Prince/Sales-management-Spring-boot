package com.nziza.sales_mgmt.service;

import com.nziza.sales_mgmt.dto.DashboardResponse;
import com.nziza.sales_mgmt.dto.ProductDTO;
import com.nziza.sales_mgmt.dto.ProductSalesDTO;
import com.nziza.sales_mgmt.repository.ProductRepository;
import com.nziza.sales_mgmt.repository.SaleItemRepository;
import com.nziza.sales_mgmt.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {
    
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final SaleItemRepository saleItemRepository;
    private final ProductService productService;
    
    public DashboardResponse getDashboardData() {
        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        
        LocalDateTime startOfMonth = LocalDateTime.of(LocalDate.now().withDayOfMonth(1), LocalTime.MIN);
        LocalDateTime endOfMonth = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        
        BigDecimal dailySales = saleRepository.sumTotalAmountBetweenDates(startOfDay, endOfDay);
        if (dailySales == null) dailySales = BigDecimal.ZERO;
        
        BigDecimal monthlySales = saleRepository.sumTotalAmountBetweenDates(startOfMonth, endOfMonth);
        if (monthlySales == null) monthlySales = BigDecimal.ZERO;
        
        Long totalProducts = productRepository.count();
        Long totalSales = saleRepository.countAllSales();
        Long lowStockCount = productRepository.countLowStockProducts();
        
        List<Object[]> bestSellingData = saleItemRepository.findBestSellingProducts();
        List<ProductSalesDTO> bestSellingProducts = bestSellingData.stream()
                .limit(10)
                .map(row -> new ProductSalesDTO(
                    (Long) row[0],
                    (String) row[1],
                    (Long) row[2]
                ))
                .collect(Collectors.toList());
        
        List<ProductDTO> lowStockProducts = productService.getLowStockProducts();
        
        return new DashboardResponse(
            dailySales,
            monthlySales,
            totalProducts,
            totalSales,
            lowStockCount,
            bestSellingProducts,
            lowStockProducts
        );
    }
}
