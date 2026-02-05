package com.election.votex.controller;

import com.election.votex.model.Voter;
import com.election.votex.repository.VoteCenterRepository;
import com.election.votex.service.VoterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/voter")
public class VoterController {

    private final VoterService voterService;
    private final VoteCenterRepository voteCenterRepository;

    public VoterController(VoterService voterService,
                           VoteCenterRepository voteCenterRepository) {
        this.voterService = voterService;
        this.voteCenterRepository = voteCenterRepository;
    }

    /* ---------- List ---------- */
    @GetMapping
    public String listVoters(Model model) {
        model.addAttribute("voters", voterService.getAllVoters());

        // Layout fragments
        model.addAttribute("submenu", "voter/voterLayout :: voterSubmenu");
        model.addAttribute("content", "voter/voterList :: voterContent");

        return "layout";
    }

    /* ---------- Create Form ---------- */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("voter", new Voter());
        model.addAttribute("voteCenters", voteCenterRepository.findAll());

        // Layout fragments
        model.addAttribute("submenu", "voter/voterLayout :: voterSubmenu");
        model.addAttribute("content", "voter/voterForm :: voterFormContent");

        return "layout";
    }

    /* ---------- Save ---------- */
    @PostMapping("/save")
    public String saveVoter(@ModelAttribute("voter") Voter voter,
                            RedirectAttributes redirectAttributes) {
        try {
            voterService.saveVoter(voter);
            redirectAttributes.addFlashAttribute("successMessage", "Voter saved successfully");
            return "redirect:/voter";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/voter/new";
        }
    }

    /* ---------- Edit Form ---------- */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("voter", voterService.getVoterById(id));
        model.addAttribute("voteCenters", voteCenterRepository.findAll());

        // Layout fragments
        model.addAttribute("submenu", "voter/voterLayout :: voterSubmenu");
        model.addAttribute("content", "voter/voterForm :: voterFormContent");

        return "layout";
    }

    /* ---------- Delete ---------- */
    @GetMapping("/delete/{id}")
    public String deleteVoter(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        voterService.deleteVoter(id);
        redirectAttributes.addFlashAttribute("successMessage", "Voter deleted successfully");
        return "redirect:/voter";
    }
}