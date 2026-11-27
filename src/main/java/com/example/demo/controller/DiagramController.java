package com.example.demo.controller;

import com.example.demo.entity.Suti;
import com.example.demo.entity.Tartalom;
import com.example.demo.repository.SutiRepository;
import com.example.demo.repository.TartalomRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DiagramController {

    private final SutiRepository sutiRepository;
    private final TartalomRepository tartalomRepository;

    public DiagramController(SutiRepository sutiRepository, TartalomRepository tartalomRepository) {
        this.sutiRepository = sutiRepository;
        this.tartalomRepository = tartalomRepository;
    }

    @GetMapping("/diagram")
    public String diagram(Model model) {
        List<Suti> sutik = sutiRepository.findAll();

        Map<String, Long> tipusDb = sutik.stream()
                .collect(Collectors.groupingBy(Suti::getTipus, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        List<Tartalom> tartalmak = tartalomRepository.findAll();
        Map<String, Long> mentesDb = tartalmak.stream()
                .collect(Collectors.groupingBy(Tartalom::getMentes, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        model.addAttribute("tipusLabels", List.copyOf(tipusDb.keySet()));
        model.addAttribute("tipusValues", List.copyOf(tipusDb.values()));
        model.addAttribute("tipusMap", tipusDb);

        model.addAttribute("mentesLabels", List.copyOf(mentesDb.keySet()));
        model.addAttribute("mentesValues", List.copyOf(mentesDb.values()));
        model.addAttribute("mentesMap", mentesDb);

        return "diagram";
    }
}
