package com.example.lab11;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@SessionAttributes({"targetNumber", "tries"})
public class GameController {

    @Autowired
    private ScoreRepository scoreRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/game")
    public String startGame(Model model) {
        int target = (int) (Math.random() * 100) + 1;
        model.addAttribute("targetNumber", target);
        model.addAttribute("tries", 0);
        model.addAttribute("message", "I'm thinking of a number between 1 and 100!");
        return "game";
    }

    @PostMapping("/guess")
    public String guess(
            @RequestParam int guess,
            @RequestParam int targetNumber,
            @RequestParam int tries,
            @RequestParam(required = false) String playerName,
            Model model,
            SessionStatus sessionStatus) {

        tries++;
        model.addAttribute("targetNumber", targetNumber);
        model.addAttribute("tries", tries);
        model.addAttribute("guess", guess);

        if (guess < targetNumber) {
            model.addAttribute("message", "Too low! Try again.");
            return "game";
        } else if (guess > targetNumber) {
            model.addAttribute("message", "Too high! Try again.");
            return "game";
        } else {
            model.addAttribute("message", "Correct! You got it in " + tries + " tries!");
            model.addAttribute("won", true);
            return "game";
        }
    }

    @PostMapping("/savescore")
    public String saveScore(
            @RequestParam String playerName,
            @RequestParam int tries,
            Model model) {

        Score newScore = new Score(playerName, tries, LocalDateTime.now());
        List<Score> scores = scoreRepository.findTop10ByOrderByTriesAsc();

        if (scores.size() < 10 || tries < scores.get(scores.size() - 1).getTries()) {
            scoreRepository.save(newScore);
            scores = scoreRepository.findTop10ByOrderByTriesAsc();
            if (scores.size() > 10) {
                scoreRepository.delete(scores.get(scores.size() - 1));
            }
        }

        return "redirect:/scores";
    }

    @GetMapping("/scores")
    public String showScores(Model model) {
        model.addAttribute("scores", scoreRepository.findTop10ByOrderByTriesAsc());
        return "scores";
    }
}