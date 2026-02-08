package com.telusko.quizApp.service;

import com.telusko.quizApp.model.Question;
import com.telusko.quizApp.model.QuestionWrapper;
import com.telusko.quizApp.model.Quiz;
import com.telusko.quizApp.model.Response;
import com.telusko.quizApp.repo.QuestionDao;
import com.telusko.quizApp.repo.QuizDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuestionDao questionDao;

    @Autowired
    private QuizDao quizDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionDao.findRandomQuestionByCategory(category, numQ);
        if (questionDao.existsByCategory(category)) {
            Quiz quiz = new Quiz();
            try{
                quiz.setTitle(title);
                quiz.setQuestions(questions);
                quizDao.save(quiz);
                return new ResponseEntity<>("Successfully created", HttpStatus.CREATED);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return new ResponseEntity<>("Failed to create Quiz Category not found", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
            try {
                Optional<Quiz> quiz = quizDao.findById(id);
                List<Question> questionFromDB = quiz.get().getQuestions();
                List<QuestionWrapper> questionForUser = new ArrayList<>();
                for (Question q : questionFromDB) {
                    QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
                    questionForUser.add(qw);
                }
                return new ResponseEntity<>(questionForUser, HttpStatus.OK);
            } catch (Exception e) {
                e.printStackTrace();
            }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        try {
            Optional<Quiz> quiz = quizDao.findById(id);
            List<Question> questions = quiz.get().getQuestions();
            int right = 0;
            int i = 0;
            for (Response response : responses) {
                if (response.getResponse().equals(questions.get(i).getRightAnswer()))
                    right++;
                i++;
            }
            return new ResponseEntity<>(right, HttpStatus.OK);
        } catch (Exception e) {
            e.toString();
        }
        return new ResponseEntity<>(0,HttpStatus.NOT_FOUND);
    }

}