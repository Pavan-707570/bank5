package com.example.BankApplication.Controller;

import com.example.BankApplication.Entity.BankUser;
import com.example.BankApplication.Service.BankUserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class BankUserController {

    @Autowired
    private BankUserService bankUserService;
    @PostMapping("/addBankUser")
    public ResponseEntity<Map<String,Object>>addBankUser(@RequestBody BankUser bankUser)
    {
        return bankUserService.saveBankUser(bankUser);
    }
    @Transactional
    @GetMapping("/bankUsers")
    public List<BankUser>getBankUsers()
    {
        return bankUserService.getAllUsers();
    }
    @GetMapping("/BankUser/{name}")
    public ResponseEntity<Map<String,Object>>findBankUser(@PathVariable String name)
    {
        return bankUserService.findByName(name);
    }
    @DeleteMapping("/Delete/{name}")
    public ResponseEntity<String>deleteBank(@PathVariable String name)
    {
        return bankUserService.delete(name);
    }
    @PutMapping("/Update")
    public ResponseEntity<Map<String,Object>>update(@RequestBody BankUser bankUser)
    {
        return bankUserService.update(bankUser);
    }
}
