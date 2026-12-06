package com.example.crudwithvaadin;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers/statistics")
public class StatisticsController {

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalCustomers", repository.count(),
                "contributorStudentId", "72924"
        );
    }
}