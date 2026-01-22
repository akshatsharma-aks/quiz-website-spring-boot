package com.akshat.quiz.service;

import com.akshat.quiz.entity.QuestionOption;
import com.akshat.quiz.entity.QuestionOption;
import com.akshat.quiz.entity.QuizQuestion;
//import com.akshat.quiz.entity.QuizQuestions;
import com.akshat.quiz.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

//    public List<QuizQuestion> getAllQuestions() {
//        List<QuizQuestion> questionRepoAll = questionRepo.findAll();
//        return questionRepoAll;
//    }
//
//    public QuizQuestion saveQuestion(QuizQuestion question) {
//        QuizQuestion save = questionRepo.save(question);
//        return save;
//    }
public List<QuizQuestion> getAllQuestions() {
    List<QuizQuestion> questionRepoAll = questionRepo.findAll();
    return questionRepoAll;
}

//    public QuizQuestions saveQuestion(QuizQuestions question) {
//        QuizQuestions save = questionRepo.save(question);
//        return save;
//    }

    public QuizQuestion saveQuestion(QuizQuestion question) {
        // Set parent reference for each option
        if (question.getOptions() != null) {
            for (QuestionOption option : question.getOptions()) {
                option.setQuestion(question);
            }
        }
        return questionRepo.save(question);
    }


}
