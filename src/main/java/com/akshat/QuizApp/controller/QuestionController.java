package com.akshat.QuizApp.controller;

import com.akshat.QuizApp.model.Question;
import com.akshat.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return new ResponseEntity<>(questionService.getQuestionsByCategory(category), HttpStatus.OK);
    }

    @PostMapping("addQuestion")
    public ResponseEntity<List<Question>> addQuestion(@RequestBody Question question) {
        return new ResponseEntity<>(questionService.addQuestion(question), HttpStatus.CREATED);
    }

    @DeleteMapping("deleteQuestion/{id}")
    public ResponseEntity<List<Question>> deleteQuestion(@PathVariable Integer id) {
        questionService.deleteQuestion(id);
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
    }

    @PutMapping("updateQuestion")
    public ResponseEntity<List<Question>> updateQuestion(@RequestBody Question question) {
        questionService.updateQuestion(question);
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
    }

    @GetMapping("difficultyLevel/{difficultyLevel}")
    public ResponseEntity<List<Question>> getQuestionsByDifficultyLevel(@PathVariable String difficultyLevel) {
        return new ResponseEntity<>(questionService.getQuestionsByDifficultyLevel(difficultyLevel), HttpStatus.OK);
    }

    @GetMapping("difficultyLevel/{difficultyLevel}/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByDifficultyLevelAndCategory(@PathVariable String difficultyLevel, @PathVariable String category) {
        List<Question> questions = questionService.getQuestionsByDifficultyLevelAndCategory(difficultyLevel, category);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

}
