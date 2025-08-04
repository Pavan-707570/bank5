package com.example.BankApplication.Repository;

import com.example.BankApplication.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.security.core.userdetails.User;

public interface UserRepository extends JpaRepository<User,Integer> {

    User findByUsername(String username);
    boolean existsByUsername(String username);
}
