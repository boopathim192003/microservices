package com.example.demo.Controller;

import com.example.demo.Model.Question;
import com.example.demo.Model.QuestionWrapper;
import com.example.demo.Model.Response;
import com.example.demo.Repository.QuestionRepository;
import com.example.demo.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;
    @Autowired
    QuestionRepository repo;
    @GetMapping("/getAllQuestions")
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions() ;
    }

    @GetMapping("/category/{category}")
    public List<Question> getAllQuestions(@PathVariable String category){
        return questionService.getQuestionsByCategory(category) ;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestions(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateQuestion(@RequestBody Question question,@PathVariable Integer id){
        return questionService.updateQuestion(question);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer id){
        questionService.deleteQuestion(id);
        return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    //generate questions
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestions(@RequestParam String category,@RequestParam Integer numQ){
        return questionService.generateQuestions(category,numQ);
    }

    //get questions
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@RequestBody List<Integer> questions){
        return questionService.getQuestionsById(questions);
    }
    //calculate result
    @PostMapping("calculate")
    public ResponseEntity<Integer> calculateResult(@RequestBody List<Response> responses){
        return questionService.calculateResult(responses);
    }
}
