//package com.akshat.quiz.entity;
//
//import com.fasterxml.jackson.annotation.JsonManagedReference;
//import jakarta.persistence.Entity;
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//public class QuizQuestions {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String questionText;
//
//    private String correctAnswer;
//
//    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
//    @JsonManagedReference
//    private List<Options> options;
//
//    // Getters & setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getQuestionText() { return questionText; }
//    public void setQuestionText(String questionText) { this.questionText = questionText; }
//
//    public String getCorrectAnswer() { return correctAnswer; }
//    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
//
//    public List<Options> getOptions() { return options; }
//    public void setOptions(List<Options> options) { this.options = options; }
//}
//
