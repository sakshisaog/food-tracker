package com.saksh.foodtracker;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate expiryDate;

    private boolean wasted;

    private String risk;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public FoodItem() {
    }

    

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isWasted() {
        return wasted;
    }

    public User getUser() {
        return user;
    }

    public String getRisk() {
        return risk;
    }

    

    public void setName(String name) {
        this.name = name;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setWasted(boolean wasted) {
        this.wasted = wasted;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setRisk(String risk) {
        this.risk = risk;
    }

    

    public long getDaysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }
}