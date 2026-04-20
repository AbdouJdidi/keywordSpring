package com.ex.keyword.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.keyword.entity.Projet;

public interface ProjetRepository extends JpaRepository<Projet, Long> {

    List<Projet> findBySujetContaining(String keyword);
}