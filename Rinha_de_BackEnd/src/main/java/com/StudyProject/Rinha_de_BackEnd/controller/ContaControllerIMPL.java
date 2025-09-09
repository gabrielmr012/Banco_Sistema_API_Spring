package com.StudyProject.Rinha_de_BackEnd.controller;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.StudyProject.Rinha_de_BackEnd.controller.interfaces.ContaController;
import com.StudyProject.Rinha_de_BackEnd.dtos.ContaBancariaDto;
import com.StudyProject.Rinha_de_BackEnd.dtos.ExtratoDto;
import com.StudyProject.Rinha_de_BackEnd.dtos.TransacaoDto;
import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;
import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;
import com.StudyProject.Rinha_de_BackEnd.services.ContaService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/conta")
public class ContaControllerIMPL implements ContaController {

    @Autowired
    private ContaService contaService;

    @GetMapping("{id}")
    public ResponseEntity<ContaBancariaDto> findById(@PathVariable Integer id){
        ContaBancaria conta = contaService.findById(id);
        ContaBancariaDto contaDto = new ContaBancariaDto(conta);
        return ResponseEntity.ok().body(contaDto);
    }

    @GetMapping
    public ResponseEntity<List<ContaBancariaDto>> listaDeConta(){
        List<ContaBancaria> lista_De_Contas = contaService.listaDeConta();

        List<ContaBancariaDto> lista_De_ClientesDto = lista_De_Contas.stream().
        map(ContaBancariaDto::new).collect(Collectors.toList());
        //ContaBancariaDto::new
        //Significa: “Para cada ContaBancaria no stream, crie um novo ContaBancariaDto usando o construtor que recebe uma ContaBancaria”

        return ResponseEntity.ok().body(lista_De_ClientesDto);

    }

    @PostMapping //funcionando
    public ResponseEntity<String> save(@RequestBody ContaBancaria contaBancaria){
        contaService.save(contaBancaria);
        return ResponseEntity.ok().body("Conta cadastrada com sucesso!");
    }
    
    @PostMapping("/update/{id}") //Funcionando
    public ResponseEntity<ContaBancariaDto> update(@PathVariable Integer id, @RequestBody ContaBancaria conta){
        conta = contaService.update(id, conta);
        ContaBancariaDto contaDto = new ContaBancariaDto(conta);
        return ResponseEntity.ok().body(contaDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id){
        contaService.delete(id);
        return ResponseEntity.ok().body("Conta Deletada com sucesso!");
    }

    @GetMapping("/transacao_por_tipo/{id_Conta_Destino}")//funcionando, mas testar o retorno do extrato que vinha com a data null
    public ResponseEntity<ExtratoDto> transacao_Por_Tipo(@PathVariable Integer id_Conta_Destino, @RequestBody TransacaoDto trnsacaoDto){
        ExtratoBancario extrato = contaService.transacao_Por_Tipo(id_Conta_Destino, trnsacaoDto.getValor(), trnsacaoDto.getTipo(), trnsacaoDto.getDescricao());
        ExtratoDto extratoDto = new ExtratoDto(extrato);
        return ResponseEntity.ok().body(extratoDto);
    }

    

    @GetMapping("/extrato_da_conta/{id_Conta}")//Retornando Null por conta do extratoService que busca um extrato por id da conta
    public ResponseEntity<List<ExtratoDto>> lista_Extrato_Conta(@PathVariable Integer id_Conta){
        List<ExtratoDto> extratoDto = contaService.extrato_Da_Conta(id_Conta);
        return ResponseEntity.ok().body(extratoDto);
    }

}
