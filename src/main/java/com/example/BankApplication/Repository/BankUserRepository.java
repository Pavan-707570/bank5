package com.example.BankApplication.Repository;

import com.example.BankApplication.Entity.BankUser;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface
BankUserRepository extends JpaRepository<BankUser,Long> {
    boolean existsByName(String name);
    BankUser findByName(String name);
    @Transactional
    void deleteByName(String name);
}
