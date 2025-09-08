package com.StudyProject.Rinha_de_BackEnd.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudyProject.Rinha_de_BackEnd.models.Clientes;   

@Repository//-> Indica ao Spring que essa é uma camada de persistência(Acessa o Banco de Dados)
public interface ClienteRepository extends JpaRepository <Clientes, Integer> {
    
}
