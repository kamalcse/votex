package com.election.votex.controller;

import com.election.votex.model.Agent;
import com.election.votex.service.AgentService;
import com.election.votex.service.VoteCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/agent") // singular
public class AgentController {

    @Autowired
    private AgentService agentService;

    @Autowired
    private VoteCenterService voteCenterService;

    // List agents
    @GetMapping
    public String listAgents(Model model) {

        model.addAttribute("agents", agentService.getAllAgents());

        // agent submenu under main top bar
        model.addAttribute("submenu", "agent/agentLayout :: agentSubmenu");

        // page content
        model.addAttribute("content", "agent/agentList :: agentContent");

        return "layout";
    }
    /*public String listAgents(Model model) {
        model.addAttribute("agents", agentService.getAllAgents());
        return "agent/agentList"; // singular folder
    }*/

    // Show form to add new agent
    @GetMapping("/new")
    public String showAgentForm(Model model) {

        model.addAttribute("agent", new Agent());
        model.addAttribute("voteCenter", voteCenterService.getAllVoteCenter());

        // same submenu for all agent pages
        model.addAttribute("submenu", "agent/agentLayout :: agentSubmenu");

        // form content
        model.addAttribute("content", "agent/agentForm :: agentFormContent");

        return "layout";
    }

    // =========================
    // Save agent
    // =========================
    @PostMapping("/save")
    public String saveAgent(@ModelAttribute("agent") Agent agent) {

        agentService.saveAgent(agent);

        return "redirect:/agent";
    }
}