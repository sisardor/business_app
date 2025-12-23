package com.landscaping.runner;

import com.landscaping.model.Quote;
import com.landscaping.repository.QuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class QuoteIngestionRunner implements ApplicationRunner  {

    @Autowired
    private QuoteRepository quoteRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        quoteRepository.save(new Quote(
                "QUOTE#2",
                "METADATA",
                "2",
                "Joe",
                "joe@mail.com",
                "7782577898",
                "Trimming",
                500,
                "weekly",
                450.00,
                450.00,
                "Active",
                Instant.now().toString()
        ));
        quoteRepository.save(new Quote(
                "QUOTE#3",
                "METADATA",
                "3",
                "Jonny",
                "Jonny@mail.com",
                "6042577898",
                "Mowing",
                500,
                "weekly",
                250.00,
                250.00,
                "Active",
                Instant.now().toString()
        ));
    }
}
