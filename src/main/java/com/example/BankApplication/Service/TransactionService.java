package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.Account;
import com.example.BankApplication.Entity.Transaction;
import com.example.BankApplication.Repository.AccountRepository;
import com.example.BankApplication.Repository.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.List;

@Slf4j
@Service
public class TransactionService {
    private static final Logger log= LoggerFactory.getLogger(TransactionService.class);

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    public ResponseEntity<Transaction> addTransaction(Transaction txn) {
        Assert.notNull(txn.getId(), "Transaction ID must not be null");
        if (transactionRepository.existsById(txn.getId())) {
            log.info("Transaction ID {} already exists", txn.getId());
            throw new RuntimeException("Transaction ID already exists");
        }
        Transaction saved = transactionRepository.save(txn);
        return ResponseEntity.ok(saved);
    }

    public String withdraw(Transaction txn) {
        Assert.notNull(txn.getAccount(), "Account must not be null");
        Long accId = txn.getAccount().getId();

        Account account = accountRepository.findById(accId)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + accId));

        double amount = txn.getAmount();

        if (account.getBalance() < amount) {
            log.error("Withdrawal amount {} exceeds balance {}", amount, account.getBalance());
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
        return "Withdrawal successful";
    }

    public String deposit(Transaction txn) {
        Assert.notNull(txn.getAccount(), "Account must not be null");
        Long accId = txn.getAccount().getId();

        Account account = accountRepository.findById(accId)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + accId));

        double amount = txn.getAmount();

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
        return "Deposit successful";
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public ResponseEntity<String> deleteTransaction(long id) {
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction ID does not exist: " + id);
        }
        transactionRepository.deleteById(id);
        log.info("Transaction with ID {} deleted successfully", id);
        return ResponseEntity.ok("Transaction deleted successfully");
    }
}