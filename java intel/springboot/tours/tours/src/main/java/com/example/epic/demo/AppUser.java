package com.example.epic.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class AppUser {
    @Id
    private String email;
    private String password;
    private String subscriptionStatus;

    public AppUser(){}
    public AppUser(String email, String password, String subscriptionStatus){
        this.email = email;
        this.password = password;
        this.subscriptionStatus = subscriptionStatus;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return  email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public String getPassword(){
        return password;
    }
    public void setSubscriptionStatus(String subscriptionStatus){
        this.subscriptionStatus = subscriptionStatus;
    }
    public String getSubscriptionStatus(){
        return subscriptionStatus;
    }

}
