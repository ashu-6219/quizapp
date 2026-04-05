package com.ashutosh.quizapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// import com.ashutosh.quizapp.model.Question;
import com.ashutosh.quizapp.model.QuestionWrapper;
import com.ashutosh.quizapp.model.Response;
import com.ashutosh.quizapp.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title){
        // return new ResponseEntity<>("I am here", HttpStatus.OK);
        return quizService.createQuiz(category, numQ, title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id){
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'getQuizQuestions'");
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'submitQuiz'");
        return quizService.calculateResult(id, responses);
    }
}
