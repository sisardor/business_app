package com.landscaping.service;

import com.landscaping.dto.CreateQuoteRequest;
import com.landscaping.dto.UpdateQuoteRequest;
import com.landscaping.model.Quote;
import com.landscaping.repository.QuoteRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class QuoteService {

    private final QuoteRepository quoteRepository;
    private final PricingService pricingService;


    public Quote createQuote(CreateQuoteRequest request) {

        String quoteId = UUID.randomUUID().toString();
//        double estimate = pricingService.calculateEstimate(
//                request.getServiceType(),
//                request.getPropertySize()
//        );
        double estimate = 33.55;
        Quote quote = Quote.builder()
                .pk("QUOTE#" + quoteId)
                .sk("METADATA")
                .quoteId(quoteId)
                .customerName(request.getCustomerName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .serviceType(request.getServiceType())
                .propertySize(request.getPropertySize())
                .frequency(request.getFrequency())
                .estimatedPrice(estimate)
                .status("NEW")
                .createdAt(Instant.now().toString())
//                .gsi1pk("STATUS#NEW")
//                .gsi1sk(Instant.now().toString())
                .build();

        quoteRepository.save(quote);
        return quote;
    }

    public Quote getQuote(String quoteId) {
        return quoteRepository.findById(quoteId);
    }

    public Quote updateQuote(String quoteId, UpdateQuoteRequest request) {
        Quote quote = getQuote(quoteId);

        if (quote == null) {
            throw new RuntimeException("Quote not found");
        }

        if (request.getFinalPrice() != null) {
            quote.setFinalPrice(request.getFinalPrice());
        }

        if (request.getStatus() != null) {
            quote.setStatus(request.getStatus());
//            quote.setGsi1pk("STATUS#" + request.getStatus());
//            quote.setGsi1sk(Instant.now().toString());
        }

        quoteRepository.save(quote);
        return quote;
    }

    public List<Quote> getQuotesByStatus(String status) {
        return quoteRepository.findByStatus(status);
    }

    public List<Quote> getAllQuotes() { return quoteRepository.getAllQuotes(); }
}
