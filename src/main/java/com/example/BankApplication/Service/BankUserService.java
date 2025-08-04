package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.BankUser;
import com.example.BankApplication.Exception.IdExistException;
import com.example.BankApplication.Exception.NameNotExistException;
import com.example.BankApplication.Repository.BankUserRepository;
import jakarta.transaction.Transactional;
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
@Transactional
public class BankUserService {

    @Autowired
    private BankUserRepository bankUserRepository;
    private static final Logger logger= LoggerFactory.getLogger(BankUserService.class);

    @Transactional
    public BankUser getWithAssociations(Long id) {
        BankUser u = bankUserRepository.findById(id).orElseThrow();
        u.getCard().size();      // initialize cards
        u.getAccounts().size();  // initialize accounts
        return u;
    }
    public ResponseEntity<Map<String,Object>>saveBankUser(BankUser bankUser) {
        logger.debug("finding the id :{}", bankUser.getId());
        if (bankUserRepository.existsById(bankUser.getId())) {
            logger.error("id already will be exit :{}", bankUser.getId());
            throw new IdExistException("id is alreay exist");
        } else {
            logger.info("id is not there we can insert the BankUser");
            Map<String, Object> obj = new HashMap<>();
            obj.put("status", "success");
            obj.put("message", "insert the BankUser");
            obj.put("Response", bankUserRepository.save(bankUser));
            return ResponseEntity.ok(obj);
        }
    }
    public List<BankUser>getAllUsers()
    {
        return bankUserRepository.findAll();
    }
    public ResponseEntity<Map<String,Object>>findByName(String name)
    {
        logger.debug("finding the BankUser based on name");
        if(bankUserRepository.existsByName(name))
        {
            logger.info("name will be exist");
            Map<String,Object>obj=new TreeMap<>();
            obj.put("status","success");
            obj.put("message","retrive BankUser");
            obj.put("response",bankUserRepository.findByName(name));
            return ResponseEntity.ok(obj);
        }
        else {
            logger.error("name not exist :{}",name);
            throw new NameNotExistException("name not exist");
        }
    }
    public ResponseEntity<String>delete(String name)
    {
        logger.debug("finding the BankUser based on name");
        if(bankUserRepository.existsByName(name))
        {
            logger.info("BankUser will found");
            bankUserRepository.deleteByName(name);
            return new ResponseEntity<>("Bank User deleted", HttpStatus.OK);
        }
        else {
            logger.error("name not found");
            throw new NameNotExistException("name not exist");
        }
    }
    public ResponseEntity<Map<String,Object>>update(BankUser bankUser)
    {
        logger.debug("finding the id");
        if(bankUserRepository.existsByName(bankUser.getName())) {
            logger.info("name will found in database");
            BankUser bu = bankUserRepository.findByName(bankUser.getName());
            bu.setId(bankUser.getId());
            bu.setName(bankUser.getName());
            bu.setSurname(bankUser.getSurname());
            bu.setTaxId(bankUser.getTaxId());
            Map<String,Object>obj=new TreeMap<>();
            bankUserRepository.save(bu);
            obj.put("status","success");
            obj.put("message","update the BankUser");
            obj.put("Response",bu);
            return ResponseEntity.ok(obj);
        }
        else {
            logger.error("name not found");
            throw new NameNotExistException("name not exist");
        }
    }
}
