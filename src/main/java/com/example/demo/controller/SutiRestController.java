package com.example.demo.controller;

import com.example.demo.entity.Suti;
import com.example.demo.repository.SutiRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sutik")
public class SutiRestController {

    private final SutiRepository repo;

    public SutiRestController(SutiRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<Suti> olvasMind() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Suti olvasEgy(@PathVariable Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new SutiNotFoundException(id));
    }

    @PostMapping
    public Suti sutiFeltolt(@RequestBody Suti ujSuti) {
        ujSuti.setId(null);
        return repo.save(ujSuti);
    }

    @PutMapping("/{id}")
    public Suti sutiModosit(@RequestBody Suti adatSuti, @PathVariable Integer id) {
        return repo.findById(id)
                .map(s -> {
                    if (adatSuti.getNev() != null && !adatSuti.getNev().isBlank()) {
                        s.setNev(adatSuti.getNev());
                    }
                    if (adatSuti.getTipus() != null && !adatSuti.getTipus().isBlank()) {
                        s.setTipus(adatSuti.getTipus());
                    }
                    s.setDijazott(adatSuti.isDijazott());
                    return repo.save(s);
                })
                .orElseGet(() -> {
                    adatSuti.setId(null);
                    return repo.save(adatSuti);
                });
    }

    @DeleteMapping("/{id}")
    public void torolSuti(@PathVariable Integer id) {
        if (!repo.existsById(id)) {
            throw new SutiNotFoundException(id);
        }
        repo.deleteById(id);
    }
}
