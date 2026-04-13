package com.nziza.sales_mgmt.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SaleRequest {
    
    @Size(max = 100)
    private String customerName;
    
    private String paymentMethod = "CASH";
    
    private String notes;
    
    @NotEmpty(message = "Sale must have at least one item")
    @Valid
    private List<SaleItemRequest> items;
}
