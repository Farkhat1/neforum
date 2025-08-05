package com.example.neforum.pro.repository;

import com.example.neforum.pro.model.Answer;
import com.example.neforum.pro.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByQuestion(Question question);
}
