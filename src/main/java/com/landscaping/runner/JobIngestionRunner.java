package com.landscaping.runner;

import com.landscaping.model.Job;
import com.landscaping.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class JobIngestionRunner implements ApplicationRunner {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        jobRepository.saveJob(new Job("1", "Lawn Mowing & Hedge Trimming", "Mow lawn and trim hedges.", 245.00));
        jobRepository.saveJob(new Job("2", "Lawn Mowing", "Mow front and backyard lawn with edging.", 45.00));
        jobRepository.saveJob(new Job("3", "Tree Trimming", "Trim small to medium trees and remove branches.", 120.00));
        jobRepository.saveJob(new Job("4", "Garden Cleanup", "Remove weeds, leaves, and debris from garden beds.", 80.00));
        jobRepository.saveJob(new Job("5", "Fence Repair", "Repair damaged wooden fence panels.", 150.00));
        jobRepository.saveJob(new Job("6", "IKEA Furniture Assembly", "Assemble IKEA furniture including beds and desks.", 95.00));
        jobRepository.saveJob(new Job("7", "Snow Removal", "Clear snow from driveway and sidewalks.", 70.00));
        jobRepository.saveJob(new Job("8", "Mulching", "Apply mulch to flower beds and trees.", 110.00));
        jobRepository.saveJob(new Job("9", "Leaf Removal", "Collect and dispose of fallen leaves.", 60.00));
        jobRepository.saveJob(new Job("10", "Pressure Washing", "Pressure wash driveway and walkways.", 130.00));

        jobRepository.saveJob(new Job("11", "Gutter Cleaning", "Clean clogged gutters and downspouts.", 85.00));
        jobRepository.saveJob(new Job("12", "Hedge Trimming", "Trim and shape hedges around property.", 75.00));
        jobRepository.saveJob(new Job("13", "Sod Installation", "Install fresh sod in designated lawn areas.", 250.00));
        jobRepository.saveJob(new Job("14", "Weed Control", "Apply weed control treatment to lawn.", 65.00));
        jobRepository.saveJob(new Job("15", "Deck Cleaning", "Clean and wash wooden deck surface.", 140.00));
        jobRepository.saveJob(new Job("16", "Patio Setup", "Arrange patio furniture and outdoor accessories.", 55.00));
        jobRepository.saveJob(new Job("17", "Yard Waste Removal", "Haul away yard waste and debris.", 90.00));
        jobRepository.saveJob(new Job("18", "Sprinkler Repair", "Fix broken sprinkler heads and leaks.", 100.00));
        jobRepository.saveJob(new Job("19", "Soil Aeration", "Aerate lawn soil to improve grass growth.", 115.00));
        jobRepository.saveJob(new Job("20", "Seasonal Yard Preparation", "Prepare yard for upcoming season.", 105.00));

    }
}
