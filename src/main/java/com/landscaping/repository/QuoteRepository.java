package com.landscaping.repository;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import com.landscaping.model.Quote;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class QuoteRepository {


    private final DynamoDBMapper dynamoDBMapper;

    public void save(Quote quote) {
        dynamoDBMapper.save(quote);
    }

    public Quote findById(String quoteId) {
        return dynamoDBMapper.load(
                Quote.class,
                "QUOTE#" + quoteId,
                "METADATA"
        );
    }

    public List<Quote> findByStatus(String status) {
        DynamoDBQueryExpression<Quote> query =
                new DynamoDBQueryExpression<Quote>()
                        .withIndexName("GSI1")
                        .withConsistentRead(false)
                        .withKeyConditionExpression("GSI1PK = :pk")
                        .withExpressionAttributeValues(
                                Map.of(":pk", new AttributeValue("STATUS#" + status))
                        );

        return dynamoDBMapper.query(Quote.class, query);
    }

    public List<Quote> getAllQuotes() {
        List<Quote> quotes = dynamoDBMapper.scan(Quote.class, new DynamoDBScanExpression());
        return quotes;
    }
}
