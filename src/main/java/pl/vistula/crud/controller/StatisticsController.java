package pl.vistula.crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.vistula.crud.service.CustomerService;

@RestController
public class StatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "72709";

    private final CustomerService customerService;

    public StatisticsController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/api/customers/statistics")
    public CustomerStatistics statistics() {
        return new CustomerStatistics(customerService.count(), CONTRIBUTOR_STUDENT_ID);
    }

    public record CustomerStatistics(int totalCustomers, String contributorStudentId) {
    }
}
