package com.example.neforum.pro.repository;

import com.example.neforum.pro.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
