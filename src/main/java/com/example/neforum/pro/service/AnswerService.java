package com.example.neforum.pro.service;

import com.example.neforum.pro.model.Answer;
import com.example.neforum.pro.model.Question;
import com.example.neforum.pro.model.User;
import com.example.neforum.pro.repository.AnswerRepository;
import com.example.neforum.pro.repository.QuestionRepository;
import com.example.neforum.pro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerService {

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    public Answer createAnswer(Long questionId, Long userId, String content) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Answer answer = new Answer();
        answer.setContent(content);
        answer.setAuthor(user);
        answer.setQuestion(question);

        return answerRepository.save(answer);
    }

    public List<Answer> getAnswersByQuestionId(Long questionId) {
        return answerRepository.findByQuestionId(questionId);
    }
}
