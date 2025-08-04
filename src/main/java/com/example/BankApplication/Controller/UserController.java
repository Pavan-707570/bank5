package com.example.BankApplication.Controller;

import com.example.BankApplication.Entity.User;
import com.example.BankApplication.Repository.UserRepository;
import com.example.BankApplication.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/Register")
    public ResponseEntity<Map<String,Object>>save(@RequestBody User user)
    {
        return userService.Register(user);
    }
    @GetMapping("/Users")
    public List<User> getAll()
    {
        return userRepository.findAll();
    }
    @GetMapping("/Data")
    public String Session(HttpServletRequest request)
    {
        return "Id created"+request.getSession().getId();
    }
    @PostMapping("/Login")
    public ResponseEntity<Map<String,Object>> login(@RequestBody User user)
    {
        if(userRepository.existsByUsername(user.getUsername()))
        {
           return userService.verify(user);
        }
        else {
            throw new RuntimeException("token fail");
        }
    }
}