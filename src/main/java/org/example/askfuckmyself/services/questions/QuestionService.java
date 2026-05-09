package org.example.askfuckmyself.services.questions;

import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.UserEntity;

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
    public QuestionEntity createQuestion(String question, UserEntity authorId, UserEntity targetId);

    /*
     * update Question
     */
    public QuestionEntity updateQuestion(QuestionEntity question, String textQuestion, String answer, UserEntity target);

    /*
     * deletes Question
     */
    public void deleteQuestion(QuestionEntity question);

    public QuestionEntity getQuestionById(int questionId);
}
