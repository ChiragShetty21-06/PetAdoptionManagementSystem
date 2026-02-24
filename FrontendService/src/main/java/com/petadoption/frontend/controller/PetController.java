package com.petadoption.frontend.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.MedicalClient;
import com.petadoption.frontend.client.PetClient;
import com.petadoption.frontend.dto.MedicalDto;
import com.petadoption.frontend.dto.PetDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/pets")
public class PetController {

    private final PetClient petClient;
    private final MedicalClient medicalClient;

    public PetController(PetClient petClient, MedicalClient medicalClient) {
        this.petClient = petClient;
        this.medicalClient = medicalClient;
    }

    @GetMapping
    public String listPets(Model model) {
        List<PetDto> pets = petClient.getAllPets();
        model.addAttribute("pets", pets);
        return "pets/list";
    }

    @GetMapping("/{id}")
    public String petDetail(@PathVariable int id, Model model) {
        PetDto pet = petClient.getPetById(id);
        model.addAttribute("pet", pet);
        MedicalDto medical = medicalClient.getMedicalRecord(id);
        model.addAttribute("medical", medical);
        return "pets/detail";
    }

    @GetMapping("/register")
    public String registerForm(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/login?role=ADMIN";
        }
        model.addAttribute("pet", new PetDto());
        return "pets/register";
    }

    @PostMapping("/register")
    public String registerPet(PetDto pet, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/login";
        }
        try {
            if (pet.getAge() != null && pet.getAge() <= 0) {
                redirectAttributes.addFlashAttribute("error", "Age must be greater than 0.");
                return "redirect:/pets/register";
            }
            pet.setPetId(0);
            petClient.registerPet(pet);
            redirectAttributes.addFlashAttribute("message", "Pet registered successfully.");
            return "redirect:/pets";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/pets/register";
        }
    }
}
