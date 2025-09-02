package com.example.demo.Service;

import com.example.demo.Model.Question;
import com.example.demo.Model.QuestionWrapper;
import com.example.demo.Model.Response;
import com.example.demo.Repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository repo;
    public ResponseEntity<String> addQuestion(Question question) {
        try {
            repo.save(question);
            return new ResponseEntity<>("created", HttpStatus.CREATED);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Not created", HttpStatus.BAD_REQUEST);
    }

    public List<Question> getAllQuestions() {
        return repo.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return repo.getQuestionsByCategory(category);
    }

    public ResponseEntity<String> updateQuestion(Question question) {
        try{
            repo.save(question);
            return new ResponseEntity<>("Data Updated",HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>("Data not updated",HttpStatus.BAD_REQUEST);
        }
    }

    public void deleteQuestion(Integer id) {
        repo.deleteById(id);
    }

    public ResponseEntity<List<Integer>> generateQuestions(String category, Integer numQ) {
        List<Integer> questions=repo.findRandomQuestionsByCategory(numQ,category);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsById(List<Integer> questions) {
        List<QuestionWrapper> wrappers=new ArrayList<>();
        List<Question> question=new ArrayList<>();
        for (Integer q:questions) {
           question.add(repo.findById(q).get());
        }
        for (Question q:question) {
            QuestionWrapper wrapper=new QuestionWrapper();
            wrapper.setId(q.getId());
            wrapper.setQuestionTitle(q.getQuestionTitle());
            wrapper.setOption1(q.getOption1());
            wrapper.setOption2(q.getOption2());
            wrapper.setOption3(q.getOption3());
            wrapper.setOption4(q.getOption4());
            wrappers.add(wrapper);
        }
        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(List<Response> responses) {
        int right=0;
        for (Response r:responses) {
            Question question=repo.findById(r.getId()).get();
            if(question.getRightAnswer().equals(r.getResponse()))right++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
