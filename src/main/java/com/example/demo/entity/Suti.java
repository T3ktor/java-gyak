package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "suti")
public class Suti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "A sütemény neve kötelező!")
    @Size(min = 2, max = 100, message = "A név 2 és 100 karakter között legyen!")
    private String nev;

    @NotBlank(message = "A típus megadása kötelező!")
    @Size(min = 2, max = 100, message = "A típus 2 és 100 karakter között legyen!")
    private String tipus;

    private boolean dijazott;

    @OneToMany(mappedBy = "suti", fetch = FetchType.EAGER)
    private List<Ar> arak = new ArrayList<>();

    @OneToMany(mappedBy = "suti", fetch = FetchType.EAGER)
    private List<Tartalom> tartalmak = new ArrayList<>();

    public Suti() {
    }

    public Suti(String nev, String tipus, boolean dijazott) {
        this.nev = nev;
        this.tipus = tipus;
        this.dijazott = dijazott;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getTipus() {
        return tipus;
    }

    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    public boolean isDijazott() {
        return dijazott;
    }

    public void setDijazott(boolean dijazott) {
        this.dijazott = dijazott;
    }

    public List<Ar> getArak() {
        return arak;
    }

    public void setArak(List<Ar> arak) {
        this.arak = arak;
    }

    public List<Tartalom> getTartalmak() {
        return tartalmak;
    }

    public void setTartalmak(List<Tartalom> tartalmak) {
        this.tartalmak = tartalmak;
    }
}
