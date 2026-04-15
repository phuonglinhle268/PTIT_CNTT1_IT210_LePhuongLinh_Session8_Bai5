package org.example.java_web_session8_bai5.controller;

import jakarta.validation.Valid;
import org.example.java_web_session8_bai5.dto.TourDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tours")
public class TourController {

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDTO());
        return "create-tour";
    }

    @PostMapping("/create")
    public String createTour(
            @Valid @ModelAttribute("tour") TourDTO tour,
            BindingResult bindingResult) {

        return "redirect:/tours";
    }
}