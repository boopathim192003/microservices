package com.example.demo.Service;

import com.example.demo.Feign.QuizInterface;
import com.example.demo.Model.QuestionWrapper;
import com.example.demo.Model.Quiz;
import com.example.demo.Model.Response;
import com.example.demo.Repository.QuizRepository;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizInterface quiz;
    @Autowired
    QuizRepository quizrepo;
    public ResponseEntity<String> getQuestions(String title, Integer numQ, String category) {

        List<Integer> questions=quiz.generateQuestions(category,numQ).getBody();

        Quiz quiz1=new Quiz();
        quiz1.setTitle(title);
        quiz1.setQuestionIds(questions);
        quizrepo.save(quiz1);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsById(Integer id) {
        Quiz quiz1 = quizrepo.getById(id);
        List<Integer> questions=new ArrayList<>();
        for (int i = 0; i <quiz1.getQuestionIds().size() ; i++) {
            questions.add(quiz1.getQuestionIds().get(i));
        }
        return quiz.getQuestions(questions);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
//       Integer result=quiz.calculateResult(responses);
//        ResponseEntity<List<QuestionWrapper>> questionWrapper= quiz.getQuestions(questions);

        return quiz.calculateResult(responses);
    }
}
