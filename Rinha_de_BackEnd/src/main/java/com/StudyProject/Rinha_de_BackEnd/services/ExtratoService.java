package com.StudyProject.Rinha_de_BackEnd.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudyProject.Rinha_de_BackEnd.exceptions.MyObjectNotFound;
import com.StudyProject.Rinha_de_BackEnd.logics.RegrasConta;
import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;
import com.StudyProject.Rinha_de_BackEnd.repositories.ExtratoBRepository;

@Service
public class ExtratoService {

    @Autowired
    private ExtratoBRepository extratoR;

    @Autowired
    private RegrasConta rConta;

    public ExtratoBancario findById(Integer id){
        ExtratoBancario extrato = extratoR.findById(id).orElseThrow(() -> new MyObjectNotFound("Extrato não encontrado", id));
        return extrato;
    }
    
    public List<ExtratoBancario> findAll(){
        List<ExtratoBancario> listaDeExtrato = extratoR.findAll();
        listaDeExtrato = rConta.order_Lista(listaDeExtrato);
        return listaDeExtrato;
    }

    public List<ExtratoBancario> findByContaId(Integer id_conta){
        List<ExtratoBancario> listaDeExtrato = extratoR.findByConta_IdContaB(id_conta);
        listaDeExtrato = rConta.order_Lista(listaDeExtrato);
        return listaDeExtrato;
    }

    public ExtratoBancario save(ExtratoBancario extrato){
        extratoR.save(extrato);
        return extrato;
    }
}
