package org.example.askfuckmyself.controller;

import jakarta.servlet.http.HttpSession;
import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.services.questionlike.QuestionLikeServiceImpl;
import org.example.askfuckmyself.services.questions.QuestionServiceImpl;
import org.example.askfuckmyself.services.user.UserServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class QuestionsController {
    
    private final QuestionServiceImpl questionServiceImpl;
    private final QuestionLikeServiceImpl questionLikeServiceImpl;
    private final UserServiceImpl userServiceImpl;

    public QuestionsController(QuestionServiceImpl questionServiceImpl, QuestionLikeServiceImpl questionLikeServiceImpl, UserServiceImpl userServiceImpl) {
        this.questionServiceImpl = questionServiceImpl;
        this.questionLikeServiceImpl = questionLikeServiceImpl;
        this.userServiceImpl = userServiceImpl;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        session.getAttribute("user");
        model.addAttribute("questions", questionServiceImpl.getQuestions());
        model.addAttribute("users", userServiceImpl.getAllUsers());
        return "dashboard";
    }

    @PostMapping("/addQuestion")
    public String addQuestion(HttpSession session, @RequestParam String question, @RequestParam int targetUserId) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        UserEntity targetUser = userServiceImpl.getUserById(targetUserId);

        questionServiceImpl.createQuestion(question, user, targetUser);

        return "redirect:/user/" + targetUserId;
    }

    @PostMapping("/likeQuestion")
    public String likeQuestion(HttpSession session, @RequestParam int questionId) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user != null) {
            QuestionEntity question = questionServiceImpl.getQuestionById(questionId);
            if (question != null) {
                questionLikeServiceImpl.questionLike(question, user);
            }
        }

        return "redirect:/dashboard";
    }

    @PostMapping("/unlikeQuestion")
    public String unlikeQuestion(HttpSession session, @RequestParam int questionId) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        questionLikeServiceImpl.questionUnlike(questionId, user.getUserId());
        return "redirect:/dashboard";
    }

    @PostMapping("/answerQuestion")
    public String answerQuestion(HttpSession session, @RequestParam int questionId, @RequestParam String answer) {
        UserEntity user = (UserEntity) session.getAttribute("user");
        if (user != null) {
            QuestionEntity q = questionServiceImpl.getQuestionById(questionId);
            if (q != null && q.getTargetId().getUserId() == user.getUserId()) {
                questionServiceImpl.updateQuestion(q, q.getQuestion(), answer, q.getTargetId());
            }
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/deleteQuestion")
    public String deleteQuestion(HttpSession session, @RequestParam int questionId) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user != null) {
            QuestionEntity q = questionServiceImpl.getQuestionById(questionId);
            if (q != null && q.getTargetId().getUserId() == user.getUserId()) {
                questionServiceImpl.deleteQuestion(q);
            }
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/deleteAnswer")
    public String deleteAnswer(HttpSession session, @RequestParam int questionId) {
        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user != null) {
            QuestionEntity q = questionServiceImpl.getQuestionById(questionId);
            if (q != null && q.getTargetId().getUserId() == user.getUserId()) {
                questionServiceImpl.updateQuestion(q, q.getQuestion(), "", q.getTargetId());
            }
        }
        return "redirect:/dashboard";
    }
}
