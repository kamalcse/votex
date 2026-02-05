package com.election.votex.controller;

import com.election.votex.repository.VoteCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private VoteCenterRepository voteCenterRepository;

    @GetMapping("/")
    public String dashboard(Model model) {

        // Count of vote centers
        long totalCenters = voteCenterRepository.count();

        // Sum of total booths
        Integer totalBooths = voteCenterRepository.sumTotalBooth();

        model.addAttribute("totalCenters", totalCenters);
        model.addAttribute("totalBooths", totalBooths != null ? totalBooths : 0);

        // No submenu on dashboard
        model.addAttribute("submenu", null);

        // Main content
        model.addAttribute("content", "index :: indexContent");
//        model.addAttribute("content", "~{index :: indexContent}");

        return "layout";
    }
}
