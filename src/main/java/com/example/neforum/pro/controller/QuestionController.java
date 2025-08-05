
package com.example.neforum.pro.controller;

import com.example.neforum.pro.model.Answer;
import com.example.neforum.pro.model.Question;
import com.example.neforum.pro.model.User;
import com.example.neforum.pro.repository.AnswerRepository;
import com.example.neforum.pro.repository.QuestionRepository;
import com.example.neforum.pro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    @Autowired
    public AnswerController(AnswerRepository answerRepository,
                            QuestionRepository questionRepository,
                            UserRepository userRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public Answer addAnswer(@RequestParam Long questionId,
                            @RequestParam Long authorId,
                            @RequestParam String content) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        User user = userRepository.findById(authorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Answer answer = new Answer();
        answer.setQuestion(question);
        answer.setAuthor(user);
        answer.setContent(content);

        return answerRepository.save(answer);
    }

    @GetMapping("/question/{questionId}")
    public List<Answer> getAnswersByQuestion(@PathVariable Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        return answerRepository.findByQuestion(question);
    }
}