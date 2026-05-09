package org.example.askfuckmyself.services.questionlike;

import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.QuestionLikeEntity;
import org.example.askfuckmyself.model.UserEntity;

public interface QuestionLikeService {
    public QuestionLikeEntity questionLike(QuestionEntity question, UserEntity user);

    public void questionUnlike(int question, int user);
}
