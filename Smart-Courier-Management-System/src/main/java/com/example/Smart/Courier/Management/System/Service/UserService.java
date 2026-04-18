package com.example.Smart.Courier.Management.System.Service;

import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
        @Autowired
        UserRepository userRepository;
        @Autowired
        PasswordEncoder passwordEncoder;

        public ResponseEntity<String>signUp(Users users)
        {
                try {
                        if (userRepository.findByUserName(users.getUserName()).isPresent()) {
                                return new ResponseEntity<>("Users Already Exists", HttpStatus.UNAUTHORIZED);
                        } else {
                                users.setPassword(passwordEncoder.encode(users.getPassword()));
                                userRepository.save(users);

                                return new ResponseEntity<>("user registered", HttpStatus.CREATED);
                        }
                } catch (Exception e) {
                        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
                }
        }
        public ResponseEntity<String>login(Users users)
        {
                try {
                        Optional<Users> newusers = userRepository.findByUserName(users.getUserName());
                        if (newusers.isEmpty()) {
                                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
                        }
                        Users dbuser=newusers.get();
                        if (!passwordEncoder.matches(users.getPassword(),dbuser.getPassword())) {
                                System.out.println("DB Password: " + newusers.get().getPassword());
                                System.out.println("Input Password: " + users.getPassword());

                                return new ResponseEntity<>("Invalid Password", HttpStatus.BAD_REQUEST);
                        }
                        return new ResponseEntity<>("Login successful",HttpStatus.OK);
                } catch (Exception e) {
                        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
                }
        }
}
