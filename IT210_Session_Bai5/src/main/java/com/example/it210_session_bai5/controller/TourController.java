package com.example.it210_session_bai5.controller;

import com.example.it210_session_bai5.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TourController {
    @GetMapping("/tour/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }
    @PostMapping("/tour/create")
    public String save(
            @Valid @ModelAttribute("tour") TourDto dto,
            BindingResult result) {
        if (result.hasErrors()) {
            return "create-tour";
        }
        return "success";
    }
}