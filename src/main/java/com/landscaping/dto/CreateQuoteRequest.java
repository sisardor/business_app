package com.landscaping.dto;

import lombok.Data;

@Data
public class CreateQuoteRequest {
    private String customerName;
    private String email;
    private String phone;
    private String serviceType;
    private Integer propertySize;
    private String frequency;
}
