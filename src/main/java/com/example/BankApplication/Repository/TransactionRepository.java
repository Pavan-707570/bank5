package com.example.BankApplication.Repository;

import com.example.BankApplication.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    //Optional<Transaction> findById(Long id);
    //boolean existsById(long id);
    //void deleteById(long id);
}
