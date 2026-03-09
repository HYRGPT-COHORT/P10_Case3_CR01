package com.deloitte.springmvc.frs.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String showLogin() {
        return "login"; // /WEB-INF/views/login.jsp
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

        // TEMP (demo only). Later replace with DB/service.
        if ("admin".equals(username) && "admin".equals(password)) {
            session.setAttribute("loggedInUser", username);
            return "redirect:/home";
        }

        model.addAttribute("error", "Invalid username/password");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}