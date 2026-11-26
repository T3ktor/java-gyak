package com.example.demo.repository;

import com.example.demo.entity.Suti;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SutiRepository extends JpaRepository<Suti, Integer> {
    List<Suti> findByTipusContainingIgnoreCase(String tipus);
    long countByDijazottTrue();
}
