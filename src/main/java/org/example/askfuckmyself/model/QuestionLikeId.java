package org.example.askfuckmyself.model;

import java.io.Serializable;


public class QuestionLikeId implements Serializable {
    private QuestionEntity questionId;
    private UserEntity userId;

    public QuestionLikeId() {
    }

    public QuestionEntity getQuestionId() {
        return questionId;
    }

    public void setQuestionId(QuestionEntity questionId) {
        this.questionId = questionId;
    }

    public UserEntity getUserId() {
        return userId;
    }

    public void setUserId(UserEntity userId) {
        this.userId = userId;
    }
}
