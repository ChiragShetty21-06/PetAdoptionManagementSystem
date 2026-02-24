package com.petadoption.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petadoption.frontend.client.MedicalClient;
import com.petadoption.frontend.client.PetClient;
import com.petadoption.frontend.client.ValidationClient;
import com.petadoption.frontend.dto.MedicalDto;
import com.petadoption.frontend.dto.PetDto;
import com.petadoption.frontend.dto.ValidationResultDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medical")
public class MedicalController {

    private final MedicalClient medicalClient;
    private final PetClient petClient;
    private final ValidationClient validationClient;

    public MedicalController(MedicalClient medicalClient, PetClient petClient, ValidationClient validationClient) {
        this.medicalClient = medicalClient;
        this.petClient = petClient;
        this.validationClient = validationClient;
    }

    @GetMapping("/vaccination")
    public String vaccinationPage(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/medical/login";
        }
        model.addAttribute("pets", petClient.getAllPets());
        return "medical/vaccination";
    }

    @GetMapping("/vaccination/{petId}")
    public String vaccinationForm(@PathVariable int petId, Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/medical/login";
        }
        MedicalDto medical = medicalClient.getMedicalRecord(petId);
        PetDto pet = petClient.getPetById(petId);
        model.addAttribute("medical", medical);
        model.addAttribute("pet", pet);
        return "medical/vaccination-form";
    }

    @PostMapping("/vaccination/{petId}")
    public String updateVaccination(@PathVariable int petId, MedicalDto medical, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/medical/login";
        }
        try {
            ValidationResultDto validation = validationClient.validateMedical(petId);
            medicalClient.updateMedicalRecord(petId, medical);
            redirectAttributes.addFlashAttribute("message", "Vaccination record updated.");
            return "redirect:/medical/vaccination/" + petId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/medical/vaccination/" + petId;
        }
    }

    @GetMapping("/certificate/{petId}")
    public String healthCertificate(@PathVariable int petId, Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/login";
        }
        MedicalDto medical = medicalClient.getMedicalRecord(petId);
        PetDto pet = petClient.getPetById(petId);
        model.addAttribute("medical", medical);
        model.addAttribute("pet", pet);
        return "medical/certificate";
    }
}
