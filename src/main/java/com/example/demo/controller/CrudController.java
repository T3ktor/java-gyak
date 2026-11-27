package com.example.demo.controller;

import com.example.demo.entity.Suti;
import com.example.demo.repository.SutiRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/crud")
public class CrudController {

    private final SutiRepository sutiRepository;

    public CrudController(SutiRepository sutiRepository) {
        this.sutiRepository = sutiRepository;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("sutik", sutiRepository.findAll(Sort.by(Sort.Direction.DESC, "id")));
        return "crud";
    }

    @GetMapping("/uj")
    public String ujSutiOldal(Model model) {
        model.addAttribute("suti", new Suti());
        return "suti-uj";
    }

    @PostMapping("/ment")
    public String mentSuti(@Valid @ModelAttribute("suti") Suti suti,
                           BindingResult bindingResult,
                           RedirectAttributes redirAttr) {
        if (bindingResult.hasErrors()) {
            return "suti-uj";
        }
        sutiRepository.save(suti);
        redirAttr.addFlashAttribute("uzenet", "Új sütemény sikeresen hozzáadva! ID=" + suti.getId());
        return "redirect:/crud";
    }

    @GetMapping("/edit/{id}")
    public String modositOldal(@PathVariable("id") Integer id, Model model, RedirectAttributes redirAttr) {
        Optional<Suti> opt = sutiRepository.findById(id);
        if (opt.isEmpty()) {
            redirAttr.addFlashAttribute("uzenet", "A keresett sütemény nem található! ID=" + id);
            return "redirect:/crud";
        }
        model.addAttribute("suti", opt.get());
        return "suti-modosit";
    }

    @PostMapping("/modosit")
    public String modositSuti(@Valid @ModelAttribute("suti") Suti suti,
                              BindingResult bindingResult,
                              RedirectAttributes redirAttr) {
        if (bindingResult.hasErrors()) {
            return "suti-modosit";
        }
        sutiRepository.save(suti);
        redirAttr.addFlashAttribute("uzenet", "Sütemény adatai módosítva! ID=" + suti.getId());
        return "redirect:/crud";
    }

    @GetMapping("/delete/{id}")
    public String torolSuti(@PathVariable("id") Integer id, RedirectAttributes redirAttr) {
        if (sutiRepository.existsById(id)) {
            sutiRepository.deleteById(id);
            redirAttr.addFlashAttribute("uzenet", "Sütemény törölve! ID=" + id);
        } else {
            redirAttr.addFlashAttribute("uzenet", "A törlendő sütemény nem található! ID=" + id);
        }
        return "redirect:/crud";
    }
}
