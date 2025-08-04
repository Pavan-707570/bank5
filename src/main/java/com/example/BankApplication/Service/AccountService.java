package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.Account;
import com.example.BankApplication.Exception.AccountIdExistException;
import com.example.BankApplication.Exception.AccountNameNotExistException;
import com.example.BankApplication.Repository.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@Slf4j
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;
    private static final Logger logger= LoggerFactory.getLogger(AccountService.class);

    public ResponseEntity<Map<String,Object>>saveAccount(Account account)
    {
        logger.debug("checking id is present or not");
        if(accountRepository.existsById(account.getId()))
        {
            logger.error("id is already exist");
            throw new AccountIdExistException("id is already exist");
        }
        else {
            logger.info("saving account");
            Map<String,Object>obj=new TreeMap<>();
            obj.put("status","success");
            obj.put("message","new Account will inserted");
            obj.put("Response",accountRepository.save(account));
            return ResponseEntity.ok(obj);
        }
    }
    public List<Account>getAllAccount()
    {
        return accountRepository.findAll();
    }
    public ResponseEntity<Map<String,Object>>getAccountUsingId(long id)
    {
        logger.debug("finding the id");
        if(accountRepository.existsById(id))
        {
            logger.info("id will be exist");
            Map<String,Object>obj1=new TreeMap<>();
            obj1.put("status","success");
            obj1.put("message","retrieve the Account based on Id");
            obj1.put("response",accountRepository.findById(id));
            return ResponseEntity.ok(obj1);
        }
        else
        {
            logger.error("id is not exist");
            throw new AccountIdExistException("id not exist");
        }
    }
    public ResponseEntity<String>delete(String accountName)
    {
        logger.debug("finding the accountName");
        if(accountRepository.existsByAccountName(accountName))
        {
            logger.info("accountName will be exist");
            accountRepository.deleteByAccountName(accountName);
            return new ResponseEntity<>("Account Deleted", HttpStatus.OK);
        }
        else {
            logger.error("account name is not exist");
            throw new AccountNameNotExistException("accountName not exist");
        }
    }
    public ResponseEntity<Map<String,Object>>update(Account account)
    {
        logger.debug("finding the Account based id");
        if(accountRepository.existsById(account.getId())) {
            logger.info("update the Account");
            Account acco = accountRepository.findAccountById(account.getId());
            acco.setAccountName(account.getAccountName());
            acco.setAccountType(account.getAccountType());
            acco.setIban(account.getIban());
            Map<String, Object> obj3 = new HashMap<>();
            obj3.put("status", "success");
            obj3.put("message", "update the Account");
            obj3.put("Response", accountRepository.save(acco));
            return ResponseEntity.ok(obj3);
        }
        else {
            logger.error("account name not exist");
            throw new AccountNameNotExistException("accountName not exist");
        }
    }
}
