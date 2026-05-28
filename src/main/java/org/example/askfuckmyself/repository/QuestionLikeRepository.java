package org.example.askfuckmyself.repository;

import jakarta.transaction.Transactional;
import org.example.askfuckmyself.model.QuestionLikeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QuestionLikeRepository extends JpaRepository<QuestionLikeEntity, Integer> {

    @Modifying
    @Transactional
    @Query("DELETE FROM QuestionLikeEntity ql WHERE ql.questionId.questionId = :qId AND ql.userId.userId = :uId")
    void deleteByQuestionIdAndUserId(@Param("qId") int questionId, @Param("uId") int userId);

    @Modifying
    @Transactional
    @Query("DELETE FROM QuestionLikeEntity ql WHERE ql.questionId.questionId = :qId")
    void deleteAllByQuestionId(@Param("qId") int questionId);

    int countByQuestionId_QuestionId(int questionId);
}
