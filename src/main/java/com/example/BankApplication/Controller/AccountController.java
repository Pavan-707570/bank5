package com.example.BankApplication.Controller;

import com.example.BankApplication.Entity.Account;
import com.example.BankApplication.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/addAccount")
    public ResponseEntity<Map<String,Object>>addAccount(@RequestBody Account account)
    {
        return accountService.saveAccount(account);
    }
    @GetMapping("/Accounts")
    public List<Account>getAll()
    {
        return accountService.getAllAccount();
    }
    @GetMapping("/Account/{id}")
    public ResponseEntity<Map<String,Object>>getAccountUsingId(@PathVariable long id)
    {
        return accountService.getAccountUsingId(id);
    }
    @DeleteMapping("/DeleteAccount")
    public ResponseEntity<String>delete1(@PathVariable String accountName) {
        return accountService.delete(accountName);
    }
    @PutMapping("/UpdateAccount")
    public ResponseEntity<Map<String,Object>>update(@RequestBody Account account)
    {
        return accountService.update(account);
    }
}
