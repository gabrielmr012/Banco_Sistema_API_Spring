package com.StudyProject.Rinha_de_BackEnd.services;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudyProject.Rinha_de_BackEnd.dtos.ExtratoDto;
import com.StudyProject.Rinha_de_BackEnd.exceptions.MyObjectNotFound;
import com.StudyProject.Rinha_de_BackEnd.exceptions.UnprocessableEntity;
import com.StudyProject.Rinha_de_BackEnd.logics.RegrasConta;
import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;
import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;
import com.StudyProject.Rinha_de_BackEnd.repositories.ContaRepository;

@Service
public class ContaService {

    @Autowired
    private ExtratoService extratoService;

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private RegrasConta rConta;


    public ContaBancaria findById(Integer id){
        ContaBancaria conta = contaRepository.findById(id).orElseThrow(()-> new MyObjectNotFound("Conta não encontrada!", id));
        return conta;
    }

    public List<ContaBancaria> listaDeConta(){
        List<ContaBancaria> listaDeContas = contaRepository.findAll();
        return listaDeContas;
    }

    public ContaBancaria save(ContaBancaria conta){
        
        if(conta.getSaldo_Atual() < 0 ){
            throw new UnprocessableEntity("Saldo inicial não pode ser negativo");
        }

        if (!rConta.validar_Saldo(conta)) {
            throw new UnprocessableEntity("Saldo não pode ser menor que o limite da conta.");
        }

        contaRepository.save(conta);
        return conta;
    }

    public ContaBancaria update(Integer id, ContaBancaria conta){
        
        ContaBancaria contaExistente = contaRepository.findById(id)
            .orElseThrow(() -> new MyObjectNotFound("Conta não encontrada!", id));

                if(conta.getCliente() != null && contaExistente.getCliente() == null){
                    contaExistente.setCliente(conta.getCliente());
                //serve pra resolver o problema caso a conta exista sem um cliente, porque ela vem nulla e esse método popula o campo nulo
                }

                if(!Objects.equals(conta.getCliente().getId_Cliente(), contaExistente.getCliente().getId_Cliente())){
                        throw new UnprocessableEntity("Não é possível alterar o cliente vinculado a essa conta!");
                    }


                if(comparar_contas(conta, contaExistente)){
                    contaExistente.setSaldo_Atual(conta.getSaldo_Atual());
                    contaExistente.setLimite_Da_Conta(conta.getLimite_Da_Conta());
                }

                if (!rConta.validar_Saldo(contaExistente)) {
                    throw new UnprocessableEntity("Saldo Inconsistente!");
                }

                contaRepository.save(contaExistente);
            return contaExistente;
    }   

    public void delete(Integer id){
        ContaBancaria conta = findById(id);
        contaRepository.delete(conta);
    }

   
    public ExtratoBancario transacao_Por_Tipo(Integer id_Conta_Destino, Integer valor, String tipo, String descricao){

        ContaBancaria contaDestino = findById(id_Conta_Destino);
        
        if(tipo.equalsIgnoreCase("c")){
           ContaBancaria conta = rConta.conta_Transaçao_Credito(contaDestino, valor, tipo, descricao);
           save(conta);
           
           ExtratoBancario extrato = new ExtratoBancario();
            extrato.setData_Da_Transacao(LocalDateTime.now());
            extrato.setValor_Da_Transacao(valor);
            extrato.setConta(contaDestino);
            extrato.setTipo_Transacao(tipo);
            extrato.setDescricao(descricao);
            extratoService.save(extrato);

            return extrato;
        }

        else if (tipo.equalsIgnoreCase("d")) {

           ContaBancaria conta = rConta.conta_Transaçao_Debito(contaDestino, valor, tipo, descricao);
           save(conta);

           ExtratoBancario extrato = new ExtratoBancario();
            extrato.setData_Da_Transacao(LocalDateTime.now());
            extrato.setValor_Da_Transacao(valor);
            extrato.setConta(contaDestino);
            extrato.setTipo_Transacao(tipo);
            extrato.setDescricao(descricao);
            extratoService.save(extrato);

           return extrato;

        } 

        else{
            throw new UnprocessableEntity("Tipo de transação inválida. Apenas 'c' para crédito ou 'd' para débito");
        }
    }
    
    public List<ExtratoDto> extrato_Da_Conta(Integer id_ContaB){
        List<ExtratoBancario> lista_Extratos_Conta = extratoService.findByContaId(id_ContaB);
        List<ExtratoDto> extratoDto = new ArrayList<>();
        for(ExtratoBancario extrato : lista_Extratos_Conta){
            ExtratoDto extratoDto2 = new ExtratoDto(extrato);
            extratoDto.add(extratoDto2);
        }

        return extratoDto;
    }

    public Boolean comparar_contas(ContaBancaria contaNova, ContaBancaria contaExistente){
            
            if(!Objects.equals(contaNova.getLimite_Da_Conta(), contaExistente.getLimite_Da_Conta()) || 
                    !Objects.equals(contaNova.getSaldo_Atual(), contaExistente.getSaldo_Atual())){
                return true;
            }

            return false;
        }

        /*
         * Consertar a consulta com lista, deve voltar um Dto 
         * pra não ocorrer um loop no retorno
         */


}
