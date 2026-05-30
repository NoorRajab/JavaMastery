package com.example.epic.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_sessions")
public class UserSession {

    @Id
    private String token;
    private String email;
    private LocalDateTime expirationDate;

    public UserSession(){}

    public UserSession(String token, String email, int validForMinutes){
        this.token = token;
        this.email = email;
        this.expirationDate = LocalDateTime.now().plusMinutes(validForMinutes);
    }
    public String getToken(){
        return token;
    }
    public String getEmail(){
        return email;
    }
    public LocalDateTime getExpirationDate(){
        return expirationDate;
    }
    public boolean isExpired(){
        return LocalDateTime.now().isAfter(expirationDate);
    }
}
