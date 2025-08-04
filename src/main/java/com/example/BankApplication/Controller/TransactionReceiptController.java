package com.example.BankApplication.Controller;


import com.example.BankApplication.Entity.TransactionReceipt;
import com.example.BankApplication.Repository.TransactionReceiptRepository;
import com.example.BankApplication.Service.TransactionReceiptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/receipts")
public class TransactionReceiptController {

    @Autowired
    private TransactionReceiptService transactionReceiptService;

    @Autowired
    private TransactionReceiptRepository transactionReceiptRepository;


    @PostMapping("/Create")
    public ResponseEntity<TransactionReceipt>save(@RequestBody TransactionReceipt transactionReceipt)
    {
       return transactionReceiptService.create(transactionReceipt);
//        TransactionReceipt saved = transactionReceiptRepository.save(transactionReceipt);
//        return ResponseEntity.ok(saved);
    }
    @GetMapping("/TransactionReceipt")
    public List<TransactionReceipt>getAllTransactionReceipt()
    {
        return transactionReceiptService.getAll();
    }
    @GetMapping("/TransactionReceipt/{id}")
    public ResponseEntity<Map<String,Object>>getTransactionReceipt(@PathVariable long id)
    {
        return transactionReceiptService.getTransactionReceiptById(id);
    }
    @DeleteMapping("/Delete/{id}")
    public ResponseEntity<String>delete(@PathVariable long id)
    {
        return transactionReceiptService.delete(id);
    }
    @PutMapping("/Update")
    public ResponseEntity<TransactionReceipt>update(@RequestBody TransactionReceipt transactionReceipt)
    {
        return transactionReceiptService.update(transactionReceipt);
    }
}
