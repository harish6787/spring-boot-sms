// package com.project.project.Sms;
// import com.project.project.Sms.SmsService;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;

// @Controller
// public class SmsController {

//     @Autowired
//     private SmsService smsService;

//     @GetMapping("/sms-gateway")
//     public String form() {
//         return "sms";
//     }

//     @PostMapping("/smsForm")
//     public String sendSms(@RequestParam String recipientNumber, @RequestParam String smsMessage, Model model) {
//         smsService.sendSms(recipientNumber, smsMessage);
//         model.addAttribute("success", "SMS Sent Successfully!");
//         return "sms";
//     }
// }