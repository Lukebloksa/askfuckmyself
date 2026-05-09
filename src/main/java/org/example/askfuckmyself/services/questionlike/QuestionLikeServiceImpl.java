package org.example.askfuckmyself.services.questionlike;

import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.QuestionLikeEntity;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.repository.QuestionLikeRepository;
import org.springframework.stereotype.Service;

@Service
public class QuestionLikeServiceImpl implements QuestionLikeService {

    public QuestionLikeRepository questionLikeRepository;

    @Override
    public QuestionLikeEntity questionLike(QuestionEntity question, UserEntity user) {
        QuestionLikeEntity questionLike = new QuestionLikeEntity();
        questionLike.setQuestionId(question);
        questionLike.setUserId(user);
        questionLikeRepository.save(questionLike);
        return questionLike;
    }

    @Override
    public void questionUnlike(int questionId, int userId) {
        questionLikeRepository.deleteQuestionLikeEntityByQuestionIdAndUserId(questionId, userId);
    }
}
