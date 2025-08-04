package com.example.BankApplication.Repository;

import com.example.BankApplication.Entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card,Long> {
    boolean existsByCardNumber(String cardNumber);
    Card findByCardNumber(String cardNumber);
    void deleteById(long id);
    boolean existsById(long id);
}
