package org.example.askfuckmyself.services.questions;

import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.QuestionLikeRepository;
import org.example.askfuckmyself.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    public QuestionRepository questionRepository;

    @Autowired
    private QuestionLikeRepository questionLikeRepository;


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
    @Transactional
    public void deleteQuestion(QuestionEntity question) {
        questionLikeRepository.deleteAllByQuestionId(question.getQuestionId());
        questionRepository.deleteQuestionByQuestionId(question.getQuestionId());
    }

    @Override
    public QuestionEntity getQuestionById(int questionId) {
        return questionRepository.findById(questionId).orElse(null);
    }

    @Override
    public List<QuestionEntity> getAnsweredQuestions(int userId) {
        return questionRepository.findByTarget_UserIdAndAnswerNot(userId, "");
    }

    @Override
    public int getQuestionCountForUser(int userId) {
        return questionRepository.countByTarget_UserId(userId);
    }

    @Override
    public int getLikesCount(int questionId) {
        return questionLikeRepository.countByQuestionId_QuestionId(questionId);
    }

    @Override
    public void answerQuestion(int questionId, String answer, int userId) {
        QuestionEntity question = getQuestionById(questionId);
        if (question == null || question.getTargetId().getUserId() != userId) {
            throw new RuntimeException("You cant answer this question");
        }
        question.setAnswer(answer);
        question.setUpdatedAt(LocalDateTime.now());
        questionRepository.save(question);
    }

    @Override
    public void deleteQuestionAuthored(int questionId, int userId) {
        QuestionEntity question = getQuestionById(questionId);
        if (question != null && question.getTargetId().getUserId() == userId) {
            questionRepository.deleteQuestionByQuestionId(questionId);
        }
    }
}
