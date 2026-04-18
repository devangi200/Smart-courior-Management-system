package com.example.Smart.Courier.Management.System.Controller;

import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class UsersController {
    @Autowired
    UserService userService;
    @PostMapping("sign-up")
    public ResponseEntity<?>registerUser(@RequestBody Users users)
    {
        return userService.signUp(users);
    }
    @PostMapping("login")
    public ResponseEntity<?>login(@RequestBody Users users)
    {
        return userService.login(users);
    }
}
