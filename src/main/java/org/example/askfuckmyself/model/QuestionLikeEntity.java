package org.example.askfuckmyself.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class QuestionLikeEntity {

    @Id
    @ManyToOne
    @JoinColumn(table = "question", name = "questionId")
    private Integer questionId;

    @Id
    @ManyToOne
    @JoinColumn(table = "user", name = "userId")
    private int userId;

    public QuestionLikeEntity(int questionId, int userId) {
        this.questionId = questionId;
        this.userId = userId;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
