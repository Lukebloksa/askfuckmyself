package org.example.askfuckmyself.repository;

import org.example.askfuckmyself.model.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<QuestionEntity, Integer> {
    List<QuestionEntity> getQuestionByAuthorId(int userId);

    QuestionEntity deleteQuestionByQuestionId(int questionId);

    List<QuestionEntity> findByTarget_UserIdAndAnswerNot(int targetId, String emptyString);

    int countByTarget_UserId(int targetId);
}
