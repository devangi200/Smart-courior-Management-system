package com.example.Smart.Courier.Management.System.Service;

import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import com.example.Smart.Courier.Management.System.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return new CustomUserDetails(
                userRepo.findByUserName(username)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found"))
        );
    }
}
