package com.billwise.backend;

import jakarta.persistence.*;

@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String merchant;
    private double amount;
    private String category;
    private String paidBy;
    private double perHead;

    public Expense() {}

    public Expense(String merchant, double amount, String category, String paidBy, double perHead) {
        this.merchant = merchant;
        this.amount = amount;
        this.category = category;
        this.paidBy = paidBy;
        this.perHead = perHead;
    }

    public Long getId() { return id; }
    public String getMerchant() { return merchant; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getPaidBy() { return paidBy; }
    public double getPerHead() { return perHead; }
}
