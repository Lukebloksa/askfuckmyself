package org.example.askfuckmyself.services.questions;

import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    public QuestionRepository questionRepository;

    @Override
    public List<QuestionEntity> getQuestions() {
        List<QuestionEntity> questions = new ArrayList<>();

        if (!questionRepository.findAll().isEmpty()) {
            questionRepository.findAll(Pageable.ofSize(15)).forEach(questions::add);
        }

        return questions;
    }

    @Override
    public List<QuestionEntity> getUserQuestions(int userId) {
        List<QuestionEntity> questions = new ArrayList<>();

        questionRepository.getQuestionByAuthorId(userId).forEach(questions::add);

        return questions;
    }

    @Override
    public QuestionEntity createQuestion(String question, UserEntity authorId, UserEntity targetId) {
        QuestionEntity questionEntity = new QuestionEntity();

        questionEntity.setQuestion(question);
        questionEntity.setAuthorId(authorId);
        questionEntity.setTargetId(targetId);
        questionEntity.setAnswer("");
        questionEntity.setCreatedAt(LocalDateTime.now());
        questionEntity.setUpdatedAt(LocalDateTime.now());

        questionRepository.save(questionEntity);

        return questionEntity;
    }

    @Override
    public QuestionEntity updateQuestion(QuestionEntity question, String textQuestion, String answer, UserEntity target) {
        question.setQuestion(textQuestion);
        question.setAnswer(answer);
        question.setTargetId(target);
        question.setUpdatedAt(LocalDateTime.now());
        questionRepository.save(question);
        return question;
    }

    @Override
    public void deleteQuestion(QuestionEntity question) {
        questionRepository.deleteQuestionByQuestionId(question.getQuestionId());
    }

    @Override
    public QuestionEntity getQuestionById(int questionId) {
        return questionRepository.findById(questionId).orElse(null);
    }
}
