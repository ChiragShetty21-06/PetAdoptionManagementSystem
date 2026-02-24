package com.petadoption.frontend.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.PetClient;
import com.petadoption.frontend.client.ValidationClient;
import com.petadoption.frontend.dto.PetDto;
import com.petadoption.frontend.dto.ValidationResultDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/volunteer")
public class VolunteerController {

    private final PetClient petClient;
    private final ValidationClient validationClient;

    public VolunteerController(PetClient petClient, ValidationClient validationClient) {
        this.petClient = petClient;
        this.validationClient = validationClient;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/volunteer/login";
        }
        model.addAttribute("username", session.getAttribute("username"));
        return "volunteer/dashboard";
    }

    @GetMapping("/pets")
    public String assignedPets(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/volunteer/login";
        }
        List<PetDto> pets = petClient.getAllPets();
        model.addAttribute("pets", pets);
        return "volunteer/assigned-pets";
    }

    @GetMapping("/pets/{id}/update")
    public String dailyUpdateForm(@PathVariable int id, Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/volunteer/login";
        }
        PetDto pet = petClient.getPetById(id);
        model.addAttribute("pet", pet);
        return "volunteer/daily-update";
    }

    @PostMapping("/pets/{id}/update")
    public String submitDailyUpdate(@PathVariable int id, String observation, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/volunteer/login";
        }
        try {
            ValidationResultDto validation = validationClient.validatePet(id);
            redirectAttributes.addFlashAttribute("message", "Daily update recorded.");
            return "redirect:/volunteer/pets";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/volunteer/pets/" + id + "/update";
        }
    }

    @GetMapping("/events")
    public String eventsPage(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/volunteer/login";
        }
        return "volunteer/events";
    }
}
