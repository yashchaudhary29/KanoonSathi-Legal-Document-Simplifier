package com.example.KanoonSathiBackend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.KanoonSathiBackend.model.Users;
import com.example.KanoonSathiBackend.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping("/email/{email}")
    public List<Users> getUsersByEmail(@PathVariable String email) throws Exception {
        return usersService.getUsersByEmail(email);
    }

    @PostMapping
    public void saveUser(@Valid@RequestBody Users user) {
        usersService.saveUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<Users> login(@RequestBody Users loginRequest) {
        try {
            Users user = usersService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {   
        usersService.deleteUser(id);
    }

    @GetMapping
    public List<Users> getAllUsers() {
        return usersService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Users getUSerById(@PathVariable Long id) throws Exception {
        return usersService.getUserById(id);     
    }   
}
