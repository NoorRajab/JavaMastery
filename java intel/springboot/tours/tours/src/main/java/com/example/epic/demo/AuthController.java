package com.example.epic.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/api/auth/register")
    public String registerUser(@RequestParam String email, @RequestParam String password){
        if(userRepository.existsById(email)){
            return "Error: Email is already registered!";
        }

        String hashedPassword = passwordEncoder.encode(password);

        AppUser newUser = new AppUser(email, password, "Free");
        userRepository.save(newUser);

        return "Success! Account created for " + email;
    }

    @PostMapping("/api/auth/login")
    public String loginUser(@RequestParam String email, @RequestParam String password){
        var userOpt = userRepository.findById(email);
        if (userOpt.isEmpty()){
            return "Error: Invalid email or password.";
        }
        AppUser user = userOpt.get();
        if (passwordEncoder.matches(password, user.getPassword())){
            return "Login Successful! Token: MOCK_SECURE_TOKEN_FOR_" + user.getEmail();
        }else{
            return "Error: Invalid email or password.";
        }
    }
    @GetMapping("/api/auth/users")
    public List<AppUser> getAllUsers(){
        return userRepository.findAll();
    }
}
