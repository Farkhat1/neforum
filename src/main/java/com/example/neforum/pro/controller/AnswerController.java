package com.example.neforum.pro.controller;

import com.example.neforum.pro.model.Answer;
import com.example.neforum.pro.model.Question;
import com.example.neforum.pro.model.User;
import com.example.neforum.pro.repository.AnswerRepository;
import com.example.neforum.pro.repository.QuestionRepository;
import com.example.neforum.pro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answers")
public class AnswerController {

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/add")
    public Answer addAnswer(@RequestParam Long questionId,
                            @RequestParam Long authorId,
                            @RequestParam String content) {
        Question question = questionRepository.findById(questionId).orElseThrow();
        User user = userRepository.findById(authorId).orElseThrow();

        Answer answer = new Answer();
        answer.setQuestion(question);
        answer.setAuthor(user);
        answer.setContent(content);

        return answerRepository.save(answer);
    }

    @GetMapping("/by-question/{questionId}")
    public List<Answer> getAnswersByQuestion(@PathVariable Long questionId) {
        Question question = questionRepository.findById(questionId).orElseThrow();
        return answerRepository.findByQuestion(question);
    }
}
