package com.example.demo.repository;

import com.example.demo.entity.Tartalom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TartalomRepository extends JpaRepository<Tartalom, Integer> {
}
