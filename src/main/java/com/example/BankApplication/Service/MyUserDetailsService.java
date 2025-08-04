package com.example.BankApplication.Service;

import com.example.BankApplication.Entity.User;
import com.example.BankApplication.Entity.UserPrincipal;
import com.example.BankApplication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepository.findByUsername(username);
        if(user.getUsername()==null)
        {
            System.out.println("user not exist");
            throw new UsernameNotFoundException("username not exist");
        }
        return new UserPrincipal(user);
    }
}
