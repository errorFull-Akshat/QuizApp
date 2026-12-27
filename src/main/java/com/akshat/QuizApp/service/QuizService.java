package com.akshat.QuizApp.service;

import com.akshat.QuizApp.Dao.QuestionDao;
import com.akshat.QuizApp.Dao.QuizDao;
import com.akshat.QuizApp.model.Question;
import com.akshat.QuizApp.model.QuestionWrapper;
import com.akshat.QuizApp.model.Quiz;
import com.akshat.QuizApp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
     QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionsFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUsers = new ArrayList<>();
        for (Question q : questionsFromDB) {
            QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUsers.add(qw);
        }
        return new ResponseEntity<>(questionsForUsers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizDao.findById(id).get();
        Map<Integer, String> answers = new HashMap<>();
        for (Response response : responses){
            answers.put(response.getId(), response.getResponse());
        }
        int right = 0;
        for(Question question : quiz.getQuestions()){
            if(question.getRightAnswer().equals(answers.get(question.getId()))){
                right++;
            }
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
