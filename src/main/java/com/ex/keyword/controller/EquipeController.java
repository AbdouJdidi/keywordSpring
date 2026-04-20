    package com.ex.keyword.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ex.keyword.entity.Equipe;
import com.ex.keyword.enumeration.Domaine;
import com.ex.keyword.repository.EquipeRepository;

@RestController
@RequestMapping("/equipes")
public class EquipeController {

    private final EquipeRepository equipeRepository;

    public EquipeController(EquipeRepository equipeRepository) {
        this.equipeRepository = equipeRepository;
    }

    // ✅ Get all equipes
    @GetMapping
    public List<Equipe> getAllEquipes() {
        return equipeRepository.findAll();
    }

    // ✅ Get equipe by ID
    @GetMapping("/{id}")
    public Equipe getEquipeById(@PathVariable Integer id) {
        return equipeRepository.findById(id).orElse(null);
    }

    // ✅ Add new equipe
    @PostMapping
    public Equipe createEquipe(@RequestBody Equipe equipe) {
        return equipeRepository.save(equipe);
    }

    // ✅ Delete equipe
    @DeleteMapping("/{id}")
    public void deleteEquipe(@PathVariable Integer id) {
        equipeRepository.deleteById(id);
    }

    // 🔥 KEYWORD QUERIES

    // Find by name
    @GetMapping("/nom/{nom}")
    public List<Equipe> getByNom(@PathVariable String nom) {
        return equipeRepository.findByNom(nom);
    }

    // Find by domaine (ENUM)
    @GetMapping("/domaine/{domaine}")
    public List<Equipe> getByDomaine(@PathVariable Domaine domaine) {
        return equipeRepository.findByDomaine(domaine);
    }

    // Search by keyword (LIKE %keyword%)
    @GetMapping("/search/{keyword}")
    public List<Equipe> searchByKeyword(@PathVariable String keyword) {
        return equipeRepository.findByNomContaining(keyword);
    }
}