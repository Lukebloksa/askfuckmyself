package org.example.askfuckmyself.controller;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {

    @GetMapping("/homepage")
    public String homepage(Model model, HttpSession session) {
        session.getAttribute("user");
        return "userPage";
    }
}
