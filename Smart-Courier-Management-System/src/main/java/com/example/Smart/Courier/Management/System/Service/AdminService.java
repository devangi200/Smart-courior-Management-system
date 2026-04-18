package com.example.Smart.Courier.Management.System.Service;

import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    public ResponseEntity<String>adduser(Users users )
    {
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        userRepository.save(users);
         return new ResponseEntity<>("user saved successfully", HttpStatus.OK);
    }

    public List<Users>getAlluser()
    {
        return userRepository.findAll();
    }

    public Users updateuser(int id,Users updateduser){
        Users existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")); // Can use a custom exception

        existingUser.setUserName(updateduser.getUserName());
        existingUser.setRole(updateduser.getRole());

        if (updateduser.getPassword() != null && !updateduser.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(updateduser.getPassword()));
        }
        return userRepository.save(existingUser);
    }

    public void deleteuser(int id)
    {
        userRepository.deleteById(id);
    }
}
