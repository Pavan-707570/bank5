package com.example.BankApplication.Service;
import com.example.BankApplication.Entity.User;
import com.example.BankApplication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authManager;

    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public ResponseEntity<Map<String,Object>>Register(User user)
    {
        Map<String,Object>obj=new HashMap<>();
        user.setPassword(encoder.encode(user.getPassword()));
        obj.put("status","success");
        obj.put("message","User Registered Successfully");
        obj.put("Response",userRepository.save(user));
        return ResponseEntity.ok(obj);
    }
    public ResponseEntity<Map<String,Object>>verify(User user) {
        Authentication authentication=authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated())
        {
            Map<String,Object>obj=new HashMap<>();
            String token=jwtService.generateToken(user.getUsername());
            obj.put("status","success");
            obj.put("message","token generated successfully");
            obj.put("response",token);
            return ResponseEntity.ok(obj);
        }
        else {
            throw new RuntimeException("token fail");
        }
    }

}
