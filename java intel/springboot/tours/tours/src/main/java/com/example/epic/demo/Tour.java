package com.example.epic.demo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "tours")
public class Tour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double mileage;
    private String routeOrder;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_email")
    @JsonIgnore
    private AppUser user;

    public Tour(){};

    public Tour(double mileage, String routeOrder, String status, AppUser user){
        this.mileage = mileage;
        this.routeOrder = routeOrder;
        this.status = status;
        this.user = user;
    }
    public Long getId() { return id; }
    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }

    public String getRouteOrder() { return routeOrder; }
    public void setRouteOrder(String routeOrder) { this.routeOrder = routeOrder; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
}
