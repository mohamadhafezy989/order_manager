package com.eman.order_manager.application.dto;


import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class OrderRequestDto {
    private UUID customerId;
    private BigDecimal totalPrice;
    private String description;
}
