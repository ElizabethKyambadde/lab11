package com.example.lab11;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "scores")
public class Score {

    @Id
    private String id;
    private String playerName;
    private int tries;
    private LocalDateTime dateTime;

    public Score() {
    }

    public Score(String playerName, int tries, LocalDateTime dateTime) {
        this.playerName = playerName;
        this.tries = tries;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getTries() { return tries; }
    public void setTries(int tries) { this.tries = tries; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
}