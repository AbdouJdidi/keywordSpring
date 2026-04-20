package com.ex.keyword.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.keyword.entity.Equipe;
import com.ex.keyword.enumeration.Domaine;

public interface EquipeRepository extends JpaRepository<Equipe, Integer> {

    List<Equipe> findByNom(String nom);

    List<Equipe> findByDomaine(Domaine domaine);

    List<Equipe> findByNomContaining(String keyword);
}