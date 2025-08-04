package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.TransactionReceipt;
import com.example.BankApplication.Repository.TransactionReceiptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TransactionReceiptService {

    @Autowired
    private TransactionReceiptRepository transactionReceiptRepository;

    public ResponseEntity<TransactionReceipt>create(TransactionReceipt transactionReceipt)
    {
        if (transactionReceipt.getId() != null) {
            // Optionally verify existence
            boolean exists = transactionReceiptRepository.existsById(transactionReceipt.getId());
            if (!exists) {
                throw new RuntimeException("TransactionReceipt with ID " + transactionReceipt.getId() + " does not exist");
            }
            // Proceed to update logic...
        }

// For creation if ID is null:
        TransactionReceipt saved = transactionReceiptRepository.save(transactionReceipt);
        return ResponseEntity.ok(saved);
    }

    public List<TransactionReceipt>getAll()
    {
        return transactionReceiptRepository.findAll();
    }

    public ResponseEntity<Map<String,Object>>getTransactionReceiptById(long id)
    {
        if(transactionReceiptRepository.existsById(id))
        {
            Map<String,Object>obj=new HashMap<>();
            obj.put("String","success");
            obj.put("message","TransactionReceipt will be created");
            obj.put("Response",transactionReceiptRepository.findById(id));
            return ResponseEntity.ok(obj);
        }
        else {
            throw new RuntimeException("id not present");
        }
    }
    public ResponseEntity<String>delete(long id)
    {
        if(transactionReceiptRepository.existsById(id))
        {
            transactionReceiptRepository.deleteById(id);
            return new ResponseEntity<>("deleted successfully",HttpStatus.OK);
        }
        else {
            throw new RuntimeException("id not found");
        }
    }
    public ResponseEntity<TransactionReceipt>update(TransactionReceipt transactionReceipt)
    {
        Optional<TransactionReceipt>obj1=transactionReceiptRepository.findById(transactionReceipt.getId());
        TransactionReceipt transactionReceipt1=obj1.get();
        transactionReceipt1.setAmount(transactionReceipt.getAmount());
        transactionReceipt1.setDescription(transactionReceipt.getDescription());
        transactionReceipt1.setTransaction(transactionReceipt.getTransaction());
        transactionReceipt1.setTransactionDate(transactionReceipt.getTransactionDate());
        transactionReceipt1.setTransactionType(transactionReceipt.getTransactionType());
        transactionReceipt1.setNewBalance(transactionReceipt.getNewBalance());
        transactionReceipt1.setPreviousBalance(transactionReceipt.getPreviousBalance());
        transactionReceiptRepository.save(transactionReceipt1);
        return ResponseEntity.ok(transactionReceipt1);
    }
}


