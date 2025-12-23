package com.landscaping.controller;


import com.landscaping.dto.CreateQuoteRequest;
import com.landscaping.dto.UpdateQuoteRequest;
import com.landscaping.model.Quote;
import com.landscaping.service.QuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quotes")
@RequiredArgsConstructor
public class QuoteController {

    private final QuoteService quoteService;

    @GetMapping
    public List<Quote> getAllQuotes () { return quoteService.getAllQuotes(); }

    @PostMapping
    public Quote create(@RequestBody CreateQuoteRequest request) {
        return quoteService.createQuote(request);
    }

    @GetMapping("/{id}")
    public Quote get(@PathVariable String id) {
        return quoteService.getQuote(id);
    }

    @PatchMapping("/{id}")
    public Quote update(
            @PathVariable String id,
            @RequestBody UpdateQuoteRequest request
    ) {
        return quoteService.updateQuote(id, request);
    }

    @GetMapping("/status/{status}")
    public List<Quote> byStatus(@PathVariable String status) {
        return quoteService.getQuotesByStatus(status);
    }
}
