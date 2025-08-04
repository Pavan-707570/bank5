package com.example.BankApplication.Controller;

import com.example.BankApplication.Entity.Card;
import com.example.BankApplication.Service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/Card")
public class CardController {

    @Autowired
    private CardService cardService;

    @PostMapping("/addCard")
    public ResponseEntity<Map<String,Object>>addCard(@RequestBody Card card)
    {
        return cardService.saveCard(card);
    }
    @GetMapping("/Cards")
    public List<Card>getAll()
    {
        return cardService.getAllCards();
    }
    @GetMapping("/Card/{cardNumber}")
    public ResponseEntity<Map<String,Object>>getCard(@PathVariable String cardNumber)
    {
        return cardService.getCardUsingName(cardNumber);
    }
    @DeleteMapping("/DeleteCard/{id}")
    public ResponseEntity<String>delete(@PathVariable long id)
    {
        return cardService.delete(id);
    }
    @PutMapping("/Update")
    public ResponseEntity<Card>update(@RequestBody Card card)
    {
        return cardService.update(card);
    }
}
