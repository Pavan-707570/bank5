package com.example.BankApplication.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CSRF {
    @GetMapping("/CSRF")
    public CsrfToken Csrf(HttpServletRequest http)
    {
        return (CsrfToken)http.getAttribute("_csrf");
    }
}
