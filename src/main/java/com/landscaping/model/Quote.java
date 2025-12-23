package com.landscaping.model;

import com.amazonaws.services.dynamodbv2.datamodeling.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@DynamoDBTable(tableName = "QUOTES")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Quote {

    @DynamoDBHashKey(attributeName = "pk")
    private String pk;

    @DynamoDBRangeKey(attributeName = "sk")
    private String sk;

    @DynamoDBAttribute
    private String quoteId;
    @DynamoDBAttribute
    private String customerName;
    @DynamoDBAttribute
    private String email;
    @DynamoDBAttribute
    private String phone;
    @DynamoDBAttribute
    private String serviceType;
    @DynamoDBAttribute
    private Integer propertySize;
    @DynamoDBAttribute
    private String frequency;
    @DynamoDBAttribute
    private Double estimatedPrice;
    @DynamoDBAttribute
    private Double finalPrice;
    @DynamoDBAttribute
    private String status;
    @DynamoDBAttribute
    private String createdAt;
//
//    @DynamoDBIndexHashKey(globalSecondaryIndexName = "GSI1", attributeName = "GSI1PK")
//    private String gsi1pk;
//
//    @DynamoDBIndexRangeKey(globalSecondaryIndexName = "GSI1", attributeName = "GSI1SK")
//    private String gsi1sk;

}