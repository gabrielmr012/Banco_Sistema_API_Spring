package com.StudyProject.Rinha_de_BackEnd.logics;


import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.StudyProject.Rinha_de_BackEnd.exceptions.UnprocessableEntity;
import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;
import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;


@Service
public class RegrasConta {

    private Transacao t = new Transacao();    
    
    public Boolean validar_Saldo(ContaBancaria contaB){
        Integer limite = contaB.getLimite_Da_Conta();
        Integer saldo_atual = contaB.getSaldo_Atual();

        if(saldo_atual < (limite * -1)){
            return false;
        } else {
            return true;
        }

    }

    public List<ExtratoBancario> order_Lista(List<ExtratoBancario> listaExtrato){
       listaExtrato.sort(Comparator.comparing(ExtratoBancario::getData_Da_Transacao).reversed());
       return listaExtrato;
    }
    
    @Transactional
    public ContaBancaria conta_Transaçao_Credito(ContaBancaria contaDestino, Integer valor, String tipo, String descricao){
            
            if(valor == null || valor <= 0){
                throw new UnprocessableEntity("Valor inválido para depósito!");
            }
            
            if(descricao.length() > 10){
                throw new UnprocessableEntity("Limite de carácteres de descrição excedido!");
            }
            
            contaDestino.setSaldo_Atual(t.transacao_C_Depositar(contaDestino.getSaldo_Atual(), valor));
            
            return contaDestino;  

    }

    @Transactional
    public ContaBancaria conta_Transaçao_Debito(ContaBancaria contaDestino, Integer valor, String tipo, String descricao){
            
            if(valor == null || valor <= 0 || contaDestino.getSaldo_Atual() < valor){
                throw new UnprocessableEntity("Valor inválido para transação de débito!");
            }

            if(descricao.length() > 10){
                throw new UnprocessableEntity("Limite de carácteres de descrição excedido!");
            }

            if(!validar_Saldo(contaDestino)){
                throw new UnprocessableEntity("Saldo insuficiente para saque!");
            }
            
            contaDestino.setSaldo_Atual(t.transacao_D_Saque(contaDestino.getSaldo_Atual(), valor));
            
            return contaDestino;    
        }

}
