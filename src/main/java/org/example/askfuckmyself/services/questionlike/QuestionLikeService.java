package org.example.askfuckmyself.services.questionlike;

import org.aspectj.weaver.patterns.TypePatternQuestions;

public interface QuestionLikeService {
    public void questionLike(TypePatternQuestions.Question question);

    public void questionUnlike(TypePatternQuestions.Question question);
}
