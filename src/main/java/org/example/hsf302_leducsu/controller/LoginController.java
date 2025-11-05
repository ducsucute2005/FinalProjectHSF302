package org.example.hsf302_leducsu.controller;

import jakarta.servlet.http.HttpSession;
import org.example.hsf302_leducsu.entity.UserAccount;
import org.example.hsf302_leducsu.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class LoginController {
    @Autowired
    private UserAccountService userAccountService;

    @GetMapping({"/", "/login"})
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        Optional<UserAccount> userOpt = userAccountService.validateLogin(username, password);

        if (userOpt.isEmpty()) {
            model.addAttribute("error", "Username or password not correct!");
            return "login";
        }

        UserAccount user = userOpt.get();
        if (user.getRole() == 3) {
            model.addAttribute("error", "You have no permission to access this function!");
            return "login";
        }

        session.setAttribute("user", user);
        return "redirect:/students";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
