package com.billwise.backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseRepository repo;
    private final RestClient restClient;

    public ExpenseController(ExpenseRepository repo) {
        this.repo = repo;
        this.restClient = RestClient.create("http://localhost:8000");
    }

    @GetMapping
    public List<Expense> getAll() {
        return repo.findAll();
    }

    @PostMapping("/parse")
    public Expense parseAndSave(@RequestBody Map<String, Object> payload) {
        String rawText = (String) payload.get("raw_text");
        String paidBy = (String) payload.getOrDefault("paidBy", "Piyush");
        int memberCount = ((Number) payload.getOrDefault("memberCount", 5)).intValue();

        Map<String, Object> parsed = restClient.post()
                .uri("/parse-text")
                .body(Map.of("raw_text", rawText))
                .retrieve()
                .body(Map.class);

        String merchant = (String) parsed.getOrDefault("merchant", "Unknown");
        double amount = ((Number) parsed.getOrDefault("amount", 0.0)).doubleValue();
        String category = (String) parsed.getOrDefault("category", "General");
        double perHead = Math.round((amount / memberCount) * 100.0) / 100.0;

        Expense expense = new Expense(merchant, amount, category, paidBy, perHead);
        return repo.save(expense);
    }
}
