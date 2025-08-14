package com.project.project.Email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class Email_controller {

    @Autowired
    private Email_service email_service;

    @GetMapping("/email-gateway")
    public String showForm() {
        return "email.html"; // If in static folder
    }

    @PostMapping("/email_send")
    public String sendMail(@RequestParam("email") String email,
                           @RequestParam("subject") String subject,
                           @RequestParam("message") String message,
                           @RequestParam("file") MultipartFile file,
                           RedirectAttributes redirectAttributes) {

        email_service.sendEmailWithAttachment(email, subject, message, file);
        redirectAttributes.addFlashAttribute("success", "Email sent successfully!");
        return "redirect:/email-gateway";
    }
}
