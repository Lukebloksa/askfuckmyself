package org.example.askfuckmyself.controller;

import jakarta.servlet.http.HttpSession;
import org.example.askfuckmyself.model.QuestionEntity;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.services.questions.QuestionServiceImpl;
import org.example.askfuckmyself.services.user.UserServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class UserController {

    private final UserServiceImpl userService;
    private final QuestionServiceImpl questionService;

    public UserController(UserServiceImpl userService, QuestionServiceImpl questionService) {
        this.userService = userService;
        this.questionService = questionService;
    }

    @GetMapping("/user/{id}")
    public String userProfile(@PathVariable int id, Model model, HttpSession session) {
        UserEntity targetUser = userService.getUserById(id);
        if (targetUser == null) {
            return "redirect:/dashboard";
        }

        List<QuestionEntity> answeredQuestions = questionService.getAnsweredQuestions(id);
        int questionCount = questionService.getQuestionCountForUser(id);

        LocalDateTime lastActivity = answeredQuestions.stream()
                .map(QuestionEntity::getUpdatedAt)
                .max(LocalDateTime::compareTo)
                .orElse(null);

        answeredQuestions.forEach(q -> {
            int likes = questionService.getLikesCount(q.getQuestionId());
        });

        model.addAttribute("profileUser", targetUser);
        model.addAttribute("answeredQuestions", answeredQuestions);
        model.addAttribute("questionCount", questionCount);
        model.addAttribute("lastActivity", lastActivity);
        model.addAttribute("currentUser", session.getAttribute("user"));

        return "userPage";
    }
}