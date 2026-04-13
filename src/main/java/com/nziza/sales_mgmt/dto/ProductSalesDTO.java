package com.nziza.sales_mgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductSalesDTO {
    private Long productId;
    private String productName;
    private Long totalQuantitySold;
}
