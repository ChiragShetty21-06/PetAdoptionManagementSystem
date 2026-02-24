package com.petadoption.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.AdopterClient;
import com.petadoption.frontend.client.ValidationClient;
import com.petadoption.frontend.dto.AdopterDto;
import com.petadoption.frontend.dto.AdopterRequest;
import com.petadoption.frontend.dto.ValidationResultDto;

@Controller
@RequestMapping("/adopter")
public class AdopterController {

    private final AdopterClient adopterClient;
    private final ValidationClient validationClient;

    public AdopterController(AdopterClient adopterClient, ValidationClient validationClient) {
        this.adopterClient = adopterClient;
        this.validationClient = validationClient;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("adopter", new AdopterRequest());
        return "adopter/register";
    }

    @PostMapping("/register")
    public String registerAdopter(AdopterRequest adopter, RedirectAttributes redirectAttributes) {
        try {
            adopterClient.registerAdopter(adopter);
            redirectAttributes.addFlashAttribute("message", "Registration successful. You can now login.");
            return "redirect:/login?role=ADOPTER";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            redirectAttributes.addFlashAttribute("adopter", adopter);
            return "redirect:/adopter/register";
        }
    }

    @GetMapping("/update/{id}")
    public String updateForm(@PathVariable int id, Model model) {
        AdopterDto dto = adopterClient.getAdopterById(id);
        AdopterRequest req = new AdopterRequest();
        req.setName(dto.getName());
        req.setAddress(dto.getAddress());
        req.setEmail(dto.getEmail());
        req.setPhone(dto.getPhone());
        req.setPreference(dto.getPreference());
        model.addAttribute("adopter", req);
        model.addAttribute("adopterId", id);
        return "adopter/update";
    }

    @PostMapping("/update/{id}")
    public String updateAdopter(@PathVariable int id, AdopterRequest adopter, RedirectAttributes redirectAttributes) {
        try {
            ValidationResultDto validation = validationClient.validateAdopter(id);
            adopterClient.updateAdopter(id, adopter);
            redirectAttributes.addFlashAttribute("message", "Adopter updated successfully.");
            return "redirect:/pets";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/adopter/update/" + id;
        }
    }
}
