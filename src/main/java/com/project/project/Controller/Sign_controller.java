package com.project.project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.project.Model.Sign_model;
import com.project.project.Repository.Sign_repository;

@Controller
public class Sign_controller {

    @Autowired
    private Sign_repository sign_repository;

    @GetMapping("/main")       //this line is write by return go to the index page....
    public String mainfun(){
        return "UI";
    }

    @GetMapping("/sms")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new Sign_model());
        return "signup"; // src/main/resources/templates/signup.html
    }

    @PostMapping("/signup")
    public String processSignup(@ModelAttribute("user") Sign_model user) {
        sign_repository.save(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new Sign_model());
        return "login"; // src/main/resources/templates/login.html
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute("user") Sign_model user, Model model) {
        Sign_model existingUser = sign_repository.findByUsername(user.getUsername());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            model.addAttribute("message", "Login Successful!");
            return "UI"; 
        } else {
            model.addAttribute("error", "Invalid username or password.");
            return "login";
        }
    }
}
