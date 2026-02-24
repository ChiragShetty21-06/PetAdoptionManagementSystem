package com.petadoption.frontend.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.AdoptionClient;
import com.petadoption.frontend.client.MedicalClient;
import com.petadoption.frontend.dto.AdoptionRequestView;
import com.petadoption.frontend.dto.MedicalDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdoptionClient adoptionClient;
    private final MedicalClient medicalClient;

    public AdminController(AdoptionClient adoptionClient, MedicalClient medicalClient) {
        this.adoptionClient = adoptionClient;
        this.medicalClient = medicalClient;
    }

    @GetMapping("/approvals")
    public String approvalPage(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/admin/login";
        }
        List<AdoptionRequestView> all = adoptionClient.getAllRequests();
        List<AdoptionRequestView> pending = all.stream()
                .filter(r -> "PENDING".equalsIgnoreCase(r.getStatus()))
                .collect(Collectors.toList());
        model.addAttribute("requests", pending);
        return "admin/approvals";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable int id, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/admin/login";
        }
        try {
            adoptionClient.approve(id);
            redirectAttributes.addFlashAttribute("message", "Request approved.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/approvals";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable int id, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/admin/login";
        }
        try {
            adoptionClient.reject(id);
            redirectAttributes.addFlashAttribute("message", "Request rejected.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/approvals";
    }
}
