package org.example.askfuckmyself.repository;

import org.example.askfuckmyself.model.QuestionLikeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionLikeRepository extends JpaRepository<QuestionLikeEntity, Integer> {
    QuestionLikeEntity deleteQuestionLikeEntityByQuestionIdAndUserId(int questionId, int userId);
}
