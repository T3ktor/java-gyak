package com.example.demo.controller;

import com.example.demo.entity.Uzenet;
import com.example.demo.repository.UzenetRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class KapcsolatController {

    private final UzenetRepository uzenetRepository;

    public KapcsolatController(UzenetRepository uzenetRepository) {
        this.uzenetRepository = uzenetRepository;
    }

    @GetMapping("/kapcsolat")
    public String kapcsolatOldal(Model model) {
        model.addAttribute("uzenet", new Uzenet());
        return "kapcsolat";
    }

    @PostMapping("/kapcsolat")
    public String uzenetKuldes(@Valid @ModelAttribute("uzenet") Uzenet uzenet,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "kapcsolat";
        }
        uzenet.setKuldesIdeje(LocalDateTime.now());
        uzenetRepository.save(uzenet);
        redirectAttributes.addFlashAttribute("siker",
                "Köszönjük! Üzenetét sikeresen rögzítettük az adatbázisban.");
        return "redirect:/kapcsolat";
    }

    @GetMapping("/uzenetek")
    public String uzenetekOldal(Model model) {
        model.addAttribute("uzenetek", uzenetRepository.findAllByOrderByKuldesIdejeDesc());
        return "uzenetek";
    }
}
