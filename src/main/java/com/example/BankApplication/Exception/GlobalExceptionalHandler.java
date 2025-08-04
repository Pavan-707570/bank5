package com.example.BankApplication.Exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import com.example.BankApplication.Exception.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class GlobalExceptionalHandler

{


    @ExceptionHandler(IdExistException.class)
    public ResponseEntity<ErrorResponse>Exception(IdExistException ex, HttpServletRequest request)
    {
        ErrorResponse obj=new ErrorResponse(ex.getMessage(),request.getRequestURI());
        return ResponseEntity.status(404).body(obj);
    }
    @ExceptionHandler(NameNotExistException.class)
    public ResponseEntity<ErrorResponse>Exception1(NameNotExistException ex1,HttpServletRequest request1)
    {
        ErrorResponse obj1=new ErrorResponse(ex1.getMessage(),request1.getRequestURI());
        return ResponseEntity.status(404).body(obj1);
    }
    @ExceptionHandler(AccountIdExistException.class)
    public ResponseEntity<ErrorResponse>Exception2(AccountIdExistException ex2,HttpServletRequest request2)
    {
        ErrorResponse obj2=new ErrorResponse(ex2.getMessage(),request2.getRequestURI());
        return ResponseEntity.status(404).body(obj2);
    }
    @ExceptionHandler(AccountNameNotExistException.class)
    public ResponseEntity<ErrorResponse>Exception3(AccountNameNotExistException ex3,HttpServletRequest request3)
    {
        ErrorResponse obj3=new ErrorResponse(ex3.getMessage(),request3.getRequestURI());
        return ResponseEntity.status(404).body(obj3);
    }
    @ExceptionHandler(CardNumberExistException.class)
    public ResponseEntity<ErrorResponse>Exception4(CardNumberExistException ex4,HttpServletRequest request4)
    {
        ErrorResponse obj4=new ErrorResponse(ex4.getMessage(),request4.getRequestURI());
        return ResponseEntity.status(404).body(obj4);
    }
    @ExceptionHandler(IdWIllNotExistException.class)
    public ResponseEntity<ErrorResponse>Exception5(IdWIllNotExistException ex5,HttpServletRequest request5)
    {
        ErrorResponse obj5=new ErrorResponse(ex5.getMessage(),request5.getRequestURI());
        return ResponseEntity.status(404).body(obj5);
    }
}
