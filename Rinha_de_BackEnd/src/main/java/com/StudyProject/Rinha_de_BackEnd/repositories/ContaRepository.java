package com.StudyProject.Rinha_de_BackEnd.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;

@Repository
public interface ContaRepository extends JpaRepository <ContaBancaria, Integer> {
    
}
