package com.example.personaltodoapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WelcomeController {

    @GetMapping("/")
    public String welcome(Model model, HttpSession session) {
        if (session.getAttribute("ownerName") != null) {
            return "redirect:/todos";
        }
        model.addAttribute("ownerName", "");
        return "welcome";
    }

    @PostMapping("/setOwner")
    public String setOwner(@RequestParam("ownerName") String ownerName,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Tên không được để trống!");
            return "redirect:/";
        }
        session.setAttribute("ownerName", ownerName.trim());
        return "redirect:/todos";
    }
}