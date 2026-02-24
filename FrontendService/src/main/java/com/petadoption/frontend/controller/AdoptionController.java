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
import com.petadoption.frontend.client.AdopterClient;
import com.petadoption.frontend.client.MedicalClient;
import com.petadoption.frontend.client.PetClient;
import com.petadoption.frontend.client.ValidationClient;
import com.petadoption.frontend.dto.AdoptionRequestDto;
import com.petadoption.frontend.dto.AdoptionRequestView;
import com.petadoption.frontend.dto.AdopterDto;
import com.petadoption.frontend.dto.PetDto;
import com.petadoption.frontend.dto.ValidationResultDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/adoption")
public class AdoptionController {

    private final AdoptionClient adoptionClient;
    private final PetClient petClient;
    private final AdopterClient adopterClient;
    private final ValidationClient validationClient;
    private final MedicalClient medicalClient;

    public AdoptionController(AdoptionClient adoptionClient, PetClient petClient, AdopterClient adopterClient,
                              ValidationClient validationClient, MedicalClient medicalClient) {
        this.adoptionClient = adoptionClient;
        this.petClient = petClient;
        this.adopterClient = adopterClient;
        this.validationClient = validationClient;
        this.medicalClient = medicalClient;
    }

    @GetMapping("/request")
    public String requestForm(Model model, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/login?role=ADOPTER";
        }
        String username = (String) session.getAttribute("username");
        AdopterDto adopter = null;
        try {
            adopter = adopterClient.getAdopterByEmail(username);
        } catch (Exception ignored) {
        }
        List<PetDto> pets = petClient.getAllPets().stream()
                .filter(p -> Boolean.FALSE.equals(p.getAdoptionStatus()))
                .collect(Collectors.toList());
        model.addAttribute("pets", pets);
        model.addAttribute("adopter", adopter);
        AdoptionRequestDto req = new AdoptionRequestDto();
        if (adopter != null) {
            req.setAdopterId(adopter.getAdopterId());
        }
        model.addAttribute("request", req);
        return "adoption/request";
    }

    @PostMapping("/request")
    public String submitRequest(AdoptionRequestDto request, RedirectAttributes redirectAttributes, HttpSession session) {
        if (session.getAttribute("token") == null) {
            return "redirect:/login";
        }
        try {
            ValidationResultDto validation = validationClient.validateAdoption(request.getPetId(), request.getAdopterId());
            if (!validation.isValid()) {
                redirectAttributes.addFlashAttribute("error", validation.getMessage());
                return "redirect:/adoption/request";
            }
            if (!medicalClient.isPetVaccinated(request.getPetId())) {
                redirectAttributes.addFlashAttribute("error", "Pet must be vaccinated before adoption.");
                return "redirect:/adoption/request";
            }
            adoptionClient.createRequest(request);
            redirectAttributes.addFlashAttribute("message", "Adoption request submitted.");
            return "redirect:/pets";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/adoption/request";
        }
    }
}
