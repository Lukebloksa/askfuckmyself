package org.example.askfuckmyself.services.questions;

import org.example.askfuckmyself.model.QuestionEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface QuestionService {

    /*
     * returns all questions
     */
    public List<QuestionEntity> getQuestions();

    /*
     * returns users questions
     */
    public List<QuestionEntity> getUserQuestions(int userId);

    /*
     * creates new question
     */
    public QuestionEntity createQuestion(String question, int userId, LocalDateTime createdAt);

    /*
     * update Question
     */
    public QuestionEntity updateQuestion(QuestionEntity question);

    /*
     * deletes Question
     */
    public void deleteQuestion(QuestionEntity question);
}
