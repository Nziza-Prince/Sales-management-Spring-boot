package com.nziza.sales_mgmt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SupplierDTO {
    
    private Long id;
    
    @NotBlank(message = "Supplier name is required")
    @Size(max = 100)
    private String name;
    
    @Size(max = 20)
    private String phone;
    
    @Email(message = "Email should be valid")
    private String email;
    
    private String address;
}
