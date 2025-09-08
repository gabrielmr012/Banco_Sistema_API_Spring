package com.StudyProject.Rinha_de_BackEnd.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;
import java.util.List;


public interface ExtratoBRepository extends JpaRepository <ExtratoBancario, Integer> {

    List<ExtratoBancario> findByConta_IdContaB(Integer id_conta);
    
}
