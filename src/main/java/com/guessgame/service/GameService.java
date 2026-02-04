package com.guessgame.service;

import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;

@Service
public class GameService {
    private static final int MIN = 1;
    private static final int MAX = 100;
    private Map<String, GameSession> sessions = new HashMap<>();
    private Random random = new Random();

    public class GameSession {
        public int secretNumber;
        public int attempts = 0;
        public boolean gameOver = false;
        public String message = "";
    }

    public String startGame() {
        String sessionId = "game_" + System.currentTimeMillis();
        GameSession session = new GameSession();
        session.secretNumber = random.nextInt(MAX - MIN + 1) + MIN;
        session.attempts = 0;
        session.gameOver = false;
        session.message = "Game started! Guess a number between " + MIN + " and " + MAX;
        sessions.put(sessionId, session);
        return sessionId;
    }

    public Map<String, Object> makeGuess(String sessionId, int guess) {
        GameSession session = sessions.get(sessionId);
        Map<String, Object> response = new HashMap<>();

        if (session == null) {
            response.put("error", "Game session not found. Start a new game.");
            return response;
        }

        if (session.gameOver) {
            response.put("error", "Game is over. Start a new game to play again.");
            return response;
        }

        session.attempts++;

        if (guess == session.secretNumber) {
            session.gameOver = true;
            session.message = "🎉 Correct! You guessed it in " + session.attempts + " attempts!";
            response.put("result", "WIN");
        } else if (guess < session.secretNumber) {
            session.message = "📈 Too low! Try a higher number.";
            response.put("result", "TOO_LOW");
        } else {
            session.message = "📉 Too high! Try a lower number.";
            response.put("result", "TOO_HIGH");
        }

        response.put("message", session.message);
        response.put("attempts", session.attempts);
        response.put("gameOver", session.gameOver);

        return response;
    }

    public Map<String, Object> getGameStatus(String sessionId) {
        GameSession session = sessions.get(sessionId);
        Map<String, Object> response = new HashMap<>();

        if (session == null) {
            response.put("error", "Game session not found.");
            return response;
        }

        response.put("attempts", session.attempts);
        response.put("gameOver", session.gameOver);
        response.put("message", session.message);

        return response;
    }

    public Map<String, String> giveHint(String sessionId) {
        GameSession session = sessions.get(sessionId);
        Map<String, String> response = new HashMap<>();

        if (session == null) {
            response.put("error", "Game session not found.");
            return response;
        }

        if (session.gameOver) {
            response.put("error", "Game is over.");
            return response;
        }

        int hint = session.secretNumber / 10 * 10;
        response.put("hint", "The number is around " + hint);
        response.put("message", "Hint: The secret number is in the range of " + hint + "-" + (hint + 10));

        return response;
    }
}
