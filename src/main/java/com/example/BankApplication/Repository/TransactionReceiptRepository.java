package com.example.BankApplication.Repository;

import com.example.BankApplication.Entity.TransactionReceipt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionReceiptRepository extends JpaRepository<TransactionReceipt,Long> {
}
