package com.StudyProject.Rinha_de_BackEnd.controller.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.StudyProject.Rinha_de_BackEnd.dtos.ContaBancariaDto;
import com.StudyProject.Rinha_de_BackEnd.dtos.ExtratoDto;
import com.StudyProject.Rinha_de_BackEnd.dtos.TransacaoDto;
import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;

public interface ContaController {

    ResponseEntity<ContaBancariaDto> findById(Integer id);
    ResponseEntity<List<ContaBancariaDto>> listaDeConta();
    ResponseEntity<String> save(ContaBancaria contaDto);
    ResponseEntity<ContaBancariaDto> update(Integer id, ContaBancaria conta);
    ResponseEntity<String> delete(Integer id);
    ResponseEntity<ExtratoDto> transacao_Por_Tipo(Integer id_Conta_Destino, TransacaoDto trnsacao);
    ResponseEntity<List<ExtratoDto>> lista_Extrato_Conta(Integer id_Conta);
    
}
