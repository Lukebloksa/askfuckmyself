package org.example.askfuckmyself.controller.auth;

import jakarta.servlet.http.HttpSession;
import org.example.askfuckmyself.model.UserEntity;
import org.example.askfuckmyself.services.auth.LogInServiceImpl;
import org.example.askfuckmyself.services.auth.RegisterServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final RegisterServiceImpl registerServiceImpl;
    private final LogInServiceImpl logInServiceImpl;

    public AuthController(RegisterServiceImpl registerServiceImpl, LogInServiceImpl logInServiceImpl) {
        this.registerServiceImpl = registerServiceImpl;
        this.logInServiceImpl = logInServiceImpl;
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/registration")
    public String registration(@RequestParam String email, @RequestParam String password, @RequestParam String fullname, @RequestParam String bio, @RequestParam int picture, Model model) {
        try {
            registerServiceImpl.registerUser(email, password, fullname, bio, picture);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Špatný e-mail nebo heslo. Zkus to znova.");
        }
        return "login";
    }
    
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model, HttpSession session) {
        try {
            UserEntity user = logInServiceImpl.logIn(email, password);
            session.setAttribute("user", user);
            return "redirect:/dashboard";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            System.out.println(e.getMessage());
            return "redirect:/login";
        }
    }
}