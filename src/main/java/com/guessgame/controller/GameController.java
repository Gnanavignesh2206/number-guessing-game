package com.guessgame.controller;

import com.guessgame.dto.GuessRequest;
import com.guessgame.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping("/start")
    public Map<String, String> startGame() {
        String sessionId = gameService.startGame();
        return Map.of("sessionId", sessionId, "message", "Game started! Guess a number between 1 and 100");
    }

    @PostMapping("/guess")
    public Map<String, Object> makeGuess(@RequestBody GuessRequest request) {
        if (request.getGuess() < 1 || request.getGuess() > 100) {
            return Map.of("error", "Please enter a number between 1 and 100");
        }
        return gameService.makeGuess(request.getSessionId(), request.getGuess());
    }

    @GetMapping("/status/{sessionId}")
    public Map<String, Object> getStatus(@PathVariable String sessionId) {
        return gameService.getGameStatus(sessionId);
    }

    @GetMapping("/hint/{sessionId}")
    public Map<String, String> getHint(@PathVariable String sessionId) {
        return gameService.giveHint(sessionId);
    }
}
