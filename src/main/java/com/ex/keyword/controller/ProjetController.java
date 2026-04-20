package com.ex.keyword.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ex.keyword.entity.Projet;
import com.ex.keyword.repository.ProjetRepository;

@RestController
@RequestMapping("/projets")
public class ProjetController {

    private final ProjetRepository projetRepository;

    public ProjetController(ProjetRepository projetRepository) {
        this.projetRepository = projetRepository;
    }

    // CREATE
    @PostMapping
    public Projet create(@RequestBody Projet projet) {
        return projetRepository.save(projet);
    }

    // GET ALL
    @GetMapping
    public List<Projet> getAll() {
        return projetRepository.findAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Projet getById(@PathVariable Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    // 🔥 KEYWORD SEARCH (IMPORTANT)
    @GetMapping("/search")
    public List<Projet> search(@RequestParam String keyword) {
        return projetRepository.findBySujetContaining(keyword);
    }
}