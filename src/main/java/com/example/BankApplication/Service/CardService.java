package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.Card;
import com.example.BankApplication.Exception.CardNumberExistException;
import com.example.BankApplication.Exception.CardNumberNotExistException;
import com.example.BankApplication.Exception.IdNotExistException;
import com.example.BankApplication.Repository.CardRepository;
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
public class CardService {

    @Autowired
    private CardRepository cardRepository;
    private static final Logger logger= LoggerFactory.getLogger(CardService.class);

    public ResponseEntity<Map<String,Object>>saveCard(Card card)
    {
        logger.debug("finding the cardNumber");
        if(cardRepository.existsByCardNumber(card.getCardNumber()))
        {
            logger.error("cardNumberExit");
            throw new CardNumberExistException("cardNumber already exist");
        }
        else {
            logger.info("cardNumber not exist");
            Map<String,Object>obj=new HashMap<>();
            obj.put("status","success");
            obj.put("message","Card will be inserted");
            obj.put("Response",cardRepository.save(card));
            return ResponseEntity.ok(obj);
        }
    }
    public List<Card>getAllCards()
    {
        return cardRepository.findAll();
    }
    public ResponseEntity<Map<String,Object>>getCardUsingName(String cardNumber)
    {
        logger.debug("finding the cardNumber");
        if(cardRepository.existsByCardNumber(cardNumber))
        {
            logger.info("fetching the cardNumber");
            Map<String,Object>obj=new HashMap<>();
            obj.put("status","success");
            obj.put("message","retrieve the card");
            obj.put("Response",cardRepository.findByCardNumber(cardNumber));
            return ResponseEntity.ok(obj);
        }
        else {
            logger.error("cardNumber not exist");
            throw new CardNumberNotExistException("cardNumber not exist");
        }
    }
    public ResponseEntity<String>delete(long id)
    {
        logger.debug("finding the id");
        if(cardRepository.existsById(id))
        {
            logger.info("id will exist");
            cardRepository.deleteById(id);
            return new ResponseEntity<>("card deleted", HttpStatus.OK);
        }
        else {
            logger.error("id doesn't exist");
            throw new IdNotExistException("id doesn't exist");
        }
    }
    public ResponseEntity<Card>update(Card card)
    {
        logger.debug("finding the cardNumber");
        if(cardRepository.existsByCardNumber(card.getCardNumber()))
        {
            logger.info("fetching the cardNumber");
            Card card1=cardRepository.findByCardNumber(card.getCardNumber());
            card1.setCardNumber(card.getCardNumber());
            card1.setCvv(card.getCvv());
            card1.setAccount(card.getAccount());
            card1.setBankUser(card.getBankUser());
            card1.setExpiryDate(card.getExpiryDate());
            return new ResponseEntity<>(cardRepository.save(card1),HttpStatus.OK);
        }
        else {
            logger.error("cardNumber not exist");
            throw new CardNumberNotExistException("cardNumber Not Exist Exception");
        }
    }
}
