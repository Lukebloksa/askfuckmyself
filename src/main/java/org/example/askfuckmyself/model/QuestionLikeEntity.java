package org.example.askfuckmyself.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@IdClass(QuestionLikeId.class)
public class QuestionLikeEntity implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "questionId")
    private QuestionEntity questionId;

    @Id
    @ManyToOne
    @JoinColumn(name = "userId")
    private UserEntity userId;

    public QuestionLikeEntity() {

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
