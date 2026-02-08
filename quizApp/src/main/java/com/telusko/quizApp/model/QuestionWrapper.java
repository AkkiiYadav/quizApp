package com.telusko.quizApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class QuestionWrapper {
    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

//    public QuestionWrapper(Integer id, String questionTitle, String option1, String option2, String option3, String option4) {
//    }
}
