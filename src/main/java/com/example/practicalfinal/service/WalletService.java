package com.example.practicalfinal.service;

import com.example.practicalfinal.entity.Wallet;
import com.example.practicalfinal.entity.TransactionHistory;
import com.example.practicalfinal.repository.WalletRepository;
import com.example.practicalfinal.repository.TransactionHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {
    
    @Autowired
    private WalletRepository walletRepository;
    
    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Ví nguồn không tồn tại"));
        
        if (fromWallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Số dư ví nguồn không đủ");
        }
        
        // Trừ tiền từ ví nguồn
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);
        
        // Tạo giao dịch cho ví nguồn (tiền ra)
        TransactionHistory fromTransaction = new TransactionHistory();
        fromTransaction.setAmount(amount.negate()); // Số âm để biểu thị tiền ra
        fromTransaction.setWallet(fromWallet);
        transactionHistoryRepository.save(fromTransaction);

        if (amount.compareTo(new BigDecimal("1000000")) > 0) {
            throw new RuntimeException("Giao dịch vượt quá giới hạn cho phép!");
        }
        
        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Ví đích không tồn tại"));
        
        // Cộng tiền vào ví đích
        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(toWallet);
        
        // Tạo giao dịch cho ví đích (tiền vào)
        TransactionHistory toTransaction = new TransactionHistory();
        toTransaction.setAmount(amount); // Số dương để biểu thị tiền vào
        toTransaction.setWallet(toWallet);
        transactionHistoryRepository.save(toTransaction);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("SYSTEM LOG: " + message);
    }
}
