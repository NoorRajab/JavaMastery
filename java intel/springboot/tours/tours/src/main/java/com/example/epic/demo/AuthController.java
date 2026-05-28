package com.example.epic.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/api/auth/register")
    public String registerUser(@RequestParam String email, @RequestParam String password){
        if(userRepository.existsById(email)){
            return "Error: Email is already registered!";
        }
        AppUser newUser = new AppUser(email, password, "Free");
        userRepository.save(newUser);

        return "Success! Account created for " + email;
    }
    @GetMapping("/api/auth/users")
    public List<AppUser> getAllUsers(){
        return userRepository.findAll();
    }
}
