package com.edtech.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.edtech.model.Question;
import com.edtech.model.Result;
import com.edtech.repository.QuestionRepository;
import com.edtech.repository.ResultRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ResultRepository resultRepository;

    @PostMapping("/submit/{userId}")
    public String submitQuiz(
            @PathVariable Long userId,
            @RequestBody Map<Long, String> answers) {

        int score = 0;

        for (Map.Entry<Long, String> entry : answers.entrySet()) {
            Question q = questionRepository.findById(entry.getKey()).orElse(null);
            if (q != null && q.getCorrectOption().equalsIgnoreCase(entry.getValue())) {
                score++;
            }
        }

        Result result = new Result();
        result.setUserId(userId);
        result.setScore(score);
        result.setAttemptDate(LocalDateTime.now());

        resultRepository.save(result);

        return "Quiz submitted successfully. Score = " + score;
    }
}
