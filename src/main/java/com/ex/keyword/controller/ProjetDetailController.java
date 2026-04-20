package com.ex.keyword.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ex.keyword.entity.ProjetDetail;
import com.ex.keyword.repository.ProjetDetailRepository;

@RestController
@RequestMapping("/details")
public class ProjetDetailController {

    private final ProjetDetailRepository repository;

    public ProjetDetailController(ProjetDetailRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ProjetDetail create(@RequestBody ProjetDetail detail) {
        return repository.save(detail);
    }

    @GetMapping
    public List<ProjetDetail> getAll() {
        return repository.findAll();
    }
}