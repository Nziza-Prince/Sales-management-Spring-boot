package com.nziza.sales_mgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class DashboardResponse {
    
    private BigDecimal dailySales;
    private BigDecimal monthlySales;
    private Long totalProducts;
    private Long totalSales;
    private Long lowStockCount;
    private List<ProductSalesDTO> bestSellingProducts;
    private List<ProductDTO> lowStockProducts;
}
