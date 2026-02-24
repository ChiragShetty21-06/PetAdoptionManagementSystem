package com.petadoption.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.SecurityClient;
import com.petadoption.frontend.dto.AuthRequestDto;
import com.petadoption.frontend.dto.AuthResponseDto;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    private final SecurityClient securityClient;

    public LoginController(SecurityClient securityClient) {
        this.securityClient = securityClient;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String role, Model model) {
        model.addAttribute("role", role != null ? role : "ADOPTER");
        return "login";
    }

    @GetMapping("/admin/login")
    public String adminLogin(Model model) {
        model.addAttribute("role", "ADMIN");
        return "login";
    }

    @GetMapping("/volunteer/login")
    public String volunteerLogin(Model model) {
        model.addAttribute("role", "VOLUNTEER");
        return "login";
    }

    @GetMapping("/medical/login")
    public String medicalLogin(Model model) {
        model.addAttribute("role", "VET");
        return "login";
    }

    @PostMapping("/login")
    public String login(AuthRequestDto request, @RequestParam(defaultValue = "ADOPTER") String role,
                        HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            AuthResponseDto response = securityClient.login(request);
            session.setAttribute("token", response.getToken());
            session.setAttribute("role", response.getRole());
            session.setAttribute("username", request.getUsername());
            return redirectByRole(response.getRole());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Invalid username or password.");
            return "redirect:/login?role=" + role;
        }
    }

    private String redirectByRole(String role) {
        return switch (role != null ? role.toUpperCase() : "") {
            case "ADMIN" -> "redirect:/admin/approvals";
            case "VOLUNTEER" -> "redirect:/volunteer/dashboard";
            case "VET" -> "redirect:/medical/vaccination";
            case "STAFF" -> "redirect:/admin/approvals";
            default -> "redirect:/";
        };
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
