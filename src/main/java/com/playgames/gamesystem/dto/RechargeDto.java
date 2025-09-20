package com.playgames.gamesystem.dto;

import java.time.LocalDateTime;

public class RechargeDto {

    private double amount;
    private LocalDateTime dateTime;

    // Constructors
    public RechargeDto() {}

    public RechargeDto(double amount, LocalDateTime dateTime) {
        this.amount = amount;
        this.dateTime = dateTime;
    }

    // Getters and Setters
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
