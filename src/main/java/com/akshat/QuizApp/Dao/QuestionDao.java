package com.akshat.QuizApp.Dao;

import com.akshat.QuizApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    List<Question> findByDifficultyLevel(String difficultyLevel);

    List<Question> findByDifficultyLevelAndCategory(String difficultyLevel, String category);

    @Query(value = "SELECT * FROM  question q WHERE q.category =:category ORDER By RANDOM() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int numQ);
}
