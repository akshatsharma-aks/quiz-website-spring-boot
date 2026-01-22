package com.akshat.quiz.repo;

import com.akshat.quiz.entity.QuizQuestion;
import com.akshat.quiz.entity.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepo extends JpaRepository<QuizQuestion, Long> {
}
