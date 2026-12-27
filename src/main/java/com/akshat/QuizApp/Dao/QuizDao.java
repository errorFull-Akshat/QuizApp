package com.akshat.QuizApp.Dao;

import com.akshat.QuizApp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz  , Integer> {
}
