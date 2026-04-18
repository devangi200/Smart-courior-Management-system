package com.example.Smart.Courier.Management.System.Controller;

import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Service.AdminService;
import com.example.Smart.Courier.Management.System.Service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin")
@PreAuthorize("hasRole/ADMIN")
public class AdminController {
    @Autowired
    AdminService adminService;
    @PostMapping("add-user")
    public ResponseEntity<String>add(@RequestBody Users user){
         adminService.adduser(user);
         return new ResponseEntity<>("user added successfully", HttpStatus.CREATED);

    }
    @GetMapping("get-users")
    public ResponseEntity<List<Users>>getall()
    {
        return  ResponseEntity.ok(adminService.getAlluser());
    }
    @PutMapping("update-user/{id}")
    public ResponseEntity<Users>update(@PathVariable int id,@RequestBody Users users)
    {
        Users updateduser=adminService.updateuser(id, users);
        return ResponseEntity.ok(updateduser);
    }

    @DeleteMapping("delete-user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        adminService.deleteuser(id);
        return ResponseEntity.ok("delete successfully");
    }
}
