package com.guessgame.dto;

public class GuessRequest {
    private String sessionId;
    private int guess;

    public GuessRequest() {}

    public GuessRequest(String sessionId, int guess) {
        this.sessionId = sessionId;
        this.guess = guess;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public int getGuess() {
        return guess;
    }

    public void setGuess(int guess) {
        this.guess = guess;
    }
}
