package com.nziza.sales_mgmt.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SaleResponse {
    
    private Long id;
    private String customerName;
    private LocalDateTime saleDate;
    private BigDecimal totalAmount;
    private String cashierName;
    private String paymentMethod;
    private String notes;
    private List<SaleItemResponse> items;
}
