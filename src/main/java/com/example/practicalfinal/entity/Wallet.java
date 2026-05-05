package com.example.practicalfinal.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "wallet")
public class Wallet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "balance", precision = 15, scale = 2)
    private BigDecimal balance;
    
    @OneToMany(
        mappedBy = "wallet",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<TransactionHistory> transactionHistories;
    
    public Wallet() {}
    
    public Wallet(BigDecimal balance) {
        this.balance = balance;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public BigDecimal getBalance() {
        return balance;
    }
    
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
    
    public List<TransactionHistory> getTransactionHistories() {
        return transactionHistories;
    }
    
    public void setTransactionHistories(List<TransactionHistory> transactionHistories) {
        this.transactionHistories = transactionHistories;
    }
    
    // Business methods
    public void addTransactionHistory(TransactionHistory transaction) {
        transactionHistories.add(transaction);
        transaction.setWallet(this);
    }
    
    public void removeTransactionHistory(TransactionHistory transaction) {
        transactionHistories.remove(transaction);
        transaction.setWallet(null);
    }
}
