package com.playgames.gamesystem.dto;

import java.time.LocalDateTime;

public class PlayedHistoryDto {
    private String gameName;
    private double amount;
    private LocalDateTime dateTime;

    public PlayedHistoryDto() {}

    public PlayedHistoryDto(String gameName, double amount, LocalDateTime dateTime) {
        this.gameName = gameName;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    // getters and setters
    public String getGameName() { return gameName; }
    public void setGameName(String gameName) { this.gameName = gameName; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
}
