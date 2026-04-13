package com.nziza.sales_mgmt.service;

import com.nziza.sales_mgmt.dto.*;
import com.nziza.sales_mgmt.entity.Product;
import com.nziza.sales_mgmt.entity.Sale;
import com.nziza.sales_mgmt.entity.SaleItem;
import com.nziza.sales_mgmt.entity.User;
import com.nziza.sales_mgmt.exception.InsufficientStockException;
import com.nziza.sales_mgmt.exception.ResourceNotFoundException;
import com.nziza.sales_mgmt.repository.ProductRepository;
import com.nziza.sales_mgmt.repository.SaleRepository;
import com.nziza.sales_mgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SaleService {
    
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    
    public Page<SaleResponse> getAllSales(Pageable pageable) {
        return saleRepository.findAll(pageable).map(this::convertToResponse);
    }
    
    public SaleResponse getSaleById(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sale not found with id: " + id));
        return convertToResponse(sale);
    }
    
    @Transactional
    public SaleResponse createSale(SaleRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User cashier = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        Sale sale = new Sale();
        sale.setCustomerName(request.getCustomerName());
        sale.setPaymentMethod(request.getPaymentMethod());
        sale.setNotes(request.getNotes());
        sale.setCashier(cashier);
        sale.setSaleDate(LocalDateTime.now());
        
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (SaleItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + itemRequest.getProductId()));
            
            if (product.getQuantity() < itemRequest.getQuantity()) {
                throw new InsufficientStockException(
                    "Insufficient stock for product: " + product.getName() + 
                    ". Available: " + product.getQuantity() + ", Requested: " + itemRequest.getQuantity()
                );
            }
            
            SaleItem saleItem = new SaleItem();
            saleItem.setProduct(product);
            saleItem.setQuantity(itemRequest.getQuantity());
            saleItem.setUnitPrice(product.getPrice());
            
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            saleItem.setSubtotal(subtotal);
            
            sale.addSaleItem(saleItem);
            totalAmount = totalAmount.add(subtotal);
            
            product.setQuantity(product.getQuantity() - itemRequest.getQuantity());
            productRepository.save(product);
        }
        
        sale.setTotalAmount(totalAmount);
        Sale savedSale = saleRepository.save(sale);
        
        return convertToResponse(savedSale);
    }
    
    private SaleResponse convertToResponse(Sale sale) {
        SaleResponse response = new SaleResponse();
        response.setId(sale.getId());
        response.setCustomerName(sale.getCustomerName());
        response.setSaleDate(sale.getSaleDate());
        response.setTotalAmount(sale.getTotalAmount());
        response.setCashierName(sale.getCashier().getFullName());
        response.setPaymentMethod(sale.getPaymentMethod());
        response.setNotes(sale.getNotes());
        
        response.setItems(sale.getSaleItems().stream()
                .map(this::convertItemToResponse)
                .toList());
        
        return response;
    }
    
    private SaleItemResponse convertItemToResponse(SaleItem item) {
        SaleItemResponse response = new SaleItemResponse();
        response.setId(item.getId());
        response.setProductId(item.getProduct().getId());
        response.setProductName(item.getProduct().getName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setSubtotal(item.getSubtotal());
        return response;
    }
}
