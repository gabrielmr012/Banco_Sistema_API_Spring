package com.StudyProject.Rinha_de_BackEnd.dtos;

import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;

public class ContaBancariaDto {

    private String nome_Cliente;
    private Integer saldo_Atual;
    private Integer limite_Da_Conta;

    public ContaBancariaDto(){}

    public ContaBancariaDto(ContaBancaria contaBancaria){
        this.nome_Cliente = contaBancaria.getCliente() != null ? contaBancaria.getCliente().getNome() : null;
        this.saldo_Atual = contaBancaria.getSaldo_Atual();
        this.limite_Da_Conta = contaBancaria.getLimite_Da_Conta();
    }

    public String getNome_Cliente() {
        return nome_Cliente;
    }

    public void setNome_Cliente(String nome_Cliente) {
        this.nome_Cliente = nome_Cliente;
    }

    public void setLimite_Da_Conta(Integer limite_Da_Conta) {
        this.limite_Da_Conta = limite_Da_Conta;
    }

    public Integer getLimite_Da_Conta() {
        return limite_Da_Conta;
    }

    public void setSaldo_Atual(Integer saldo_Atual) {
        this.saldo_Atual = saldo_Atual;
    }
    
    public Integer getSaldo_Atual() {
        return saldo_Atual;
    }

}
