package com.example.demo.controller;

import com.example.demo.repository.ArRepository;
import com.example.demo.repository.SutiRepository;
import com.example.demo.repository.TartalomRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final SutiRepository sutiRepository;
    private final ArRepository arRepository;
    private final TartalomRepository tartalomRepository;

    public HomeController(SutiRepository sutiRepository,
                          ArRepository arRepository,
                          TartalomRepository tartalomRepository) {
        this.sutiRepository = sutiRepository;
        this.arRepository = arRepository;
        this.tartalomRepository = tartalomRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("sutiCount", sutiRepository.count());
        model.addAttribute("arCount", arRepository.count());
        model.addAttribute("tartalomCount", tartalomRepository.count());
        model.addAttribute("dijazottCount", sutiRepository.countByDijazottTrue());
        model.addAttribute("kiemeltSutik", sutiRepository.findAll().stream()
                .filter(s -> s.isDijazott())
                .limit(6)
                .toList());
        return "home";
    }

    @GetMapping("/uzenetek")
    public String uzenetekPlaceholder() {
        return "uzenetek";
    }

    @GetMapping("/crud")
    public String crudPlaceholder() {
        return "crud";
    }
}
