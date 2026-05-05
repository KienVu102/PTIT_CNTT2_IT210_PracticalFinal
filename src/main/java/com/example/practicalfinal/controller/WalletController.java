package com.example.practicalfinal.controller;

import com.example.practicalfinal.entity.TransactionHistory;
import com.example.practicalfinal.entity.Wallet;
import com.example.practicalfinal.service.WalletService;
import com.example.practicalfinal.repository.TransactionHistoryRepository;
import com.example.practicalfinal.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Controller
public class WalletController {
    
    @Autowired
    private WalletService walletService;
    
    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;
    
    @Autowired
    private WalletRepository walletRepository;
    
    @GetMapping("/")
    public String index(Model model) {
        List<Wallet> wallets = walletRepository.findAll();
        model.addAttribute("wallets", wallets);
        return "index";
    }
    
    @GetMapping("/api/wallets")
    @ResponseBody
    public ResponseEntity<?> getAllWallets() {
        try {
            List<Wallet> wallets = walletRepository.findAll();
            return ResponseEntity.ok(Map.of("wallets", wallets));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/api/transactions/all")
    @ResponseBody
    public ResponseEntity<?> getAllTransactions() {
        try {
            List<TransactionHistory> transactions = transactionHistoryRepository.findAll();
            return ResponseEntity.ok(Map.of("transactions", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @PostMapping("/api/wallet/transfer")
    @ResponseBody
    public ResponseEntity<?> transferMoney(@RequestBody Map<String, Object> request) {
        try {
            Long fromWalletId = Long.valueOf(request.get("fromWalletId").toString());
            Long toWalletId = Long.valueOf(request.get("toWalletId").toString());
            BigDecimal amount = new BigDecimal(request.get("amount").toString());
            
            walletService.transferMoney(fromWalletId, toWalletId, amount);
            
            return ResponseEntity.ok(Map.of(
                "message", "Chuyển tiền thành công",
                "fromWalletId", fromWalletId,
                "toWalletId", toWalletId,
                "amount", amount
            ));
        } catch (Exception e) {
            walletService.saveSystemLog("Lỗi chuyển tiền: " + e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/api/transactions/wallet/{walletId}")
    @ResponseBody
    public ResponseEntity<?> getTransactionsByWallet(
            @PathVariable Long walletId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<TransactionHistory> transactions = transactionHistoryRepository
                .findByWalletId(walletId, pageable);
            
            return ResponseEntity.ok(Map.of(
                "walletId", walletId,
                "transactions", transactions.getContent(),
                "currentPage", page,
                "totalPages", transactions.getTotalPages(),
                "totalElements", transactions.getTotalElements()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/api/transactions/amount-greater")
    @ResponseBody
    public ResponseEntity<?> getTransactionsWithAmountGreaterThan(
            @RequestParam BigDecimal minAmount) {
        
        try {
            List<TransactionHistory> transactions = transactionHistoryRepository
                .findTransactionsWithAmountGreaterThan(minAmount);
            
            return ResponseEntity.ok(Map.of(
                "minAmount", minAmount,
                "transactions", transactions,
                "count", transactions.size()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "error", e.getMessage()
            ));
        }
    }
}
