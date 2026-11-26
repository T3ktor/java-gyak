package com.example.demo.controller;

import com.example.demo.repository.ArRepository;
import com.example.demo.repository.SutiRepository;
import com.example.demo.repository.TartalomRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdatbazisController {

    private final SutiRepository sutiRepository;
    private final ArRepository arRepository;
    private final TartalomRepository tartalomRepository;

    public AdatbazisController(SutiRepository sutiRepository,
                               ArRepository arRepository,
                               TartalomRepository tartalomRepository) {
        this.sutiRepository = sutiRepository;
        this.arRepository = arRepository;
        this.tartalomRepository = tartalomRepository;
    }

    @GetMapping("/adatbazis")
    public String adatbazis(Model model) {
        model.addAttribute("sutik", sutiRepository.findAll());
        model.addAttribute("arak", arRepository.findAll());
        model.addAttribute("tartalmak", tartalomRepository.findAll());
        model.addAttribute("sutiCount", sutiRepository.count());
        model.addAttribute("arCount", arRepository.count());
        model.addAttribute("tartalomCount", tartalomRepository.count());
        model.addAttribute("dijazottCount", sutiRepository.countByDijazottTrue());
        return "adatbazis";
    }
}
