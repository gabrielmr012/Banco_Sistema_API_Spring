package com.StudyProject.Rinha_de_BackEnd.controller.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.StudyProject.Rinha_de_BackEnd.dtos.ClienteDto;
import com.StudyProject.Rinha_de_BackEnd.models.Clientes;

public interface ClienteController {

    ResponseEntity<ClienteDto> findById(Integer id);
    ResponseEntity<List<ClienteDto>> findAll();
    ResponseEntity<String> save(Clientes cliente);
    ResponseEntity<ClienteDto> update(Integer id, Clientes cliente);
    ResponseEntity<String> delete(Integer id);

}
