package com.landscaping.dto;

import lombok.Data;

@Data
public class UpdateQuoteRequest {
    private Double finalPrice;
    private String status;
}
