package com.landscaping.model;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBAttribute;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@DynamoDBTable(tableName = "JOB_INFO_TABLE")
public class Job {

    @DynamoDBHashKey(attributeName = "JobId")
    private String jobId;

    @DynamoDBAttribute(attributeName = "JobTitle")
    private String jobTitle;

    @DynamoDBAttribute(attributeName = "JobDescription")
    private String jobDescription;

    @DynamoDBAttribute(attributeName = "JobPrice")
    private Double jobPrice;
}
