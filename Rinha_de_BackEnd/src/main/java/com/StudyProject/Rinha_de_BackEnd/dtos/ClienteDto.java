package com.StudyProject.Rinha_de_BackEnd.dtos;


public class ClienteDto {
    
    private String nome;
    private ContaBancariaDto conta;

    public ClienteDto(){}

    public ClienteDto(String nome, ContaBancariaDto conta){
        this.nome = nome;
        this.conta = conta;
    }

    public ContaBancariaDto getConta() {
        return conta;
    }

    public void setConta(ContaBancariaDto conta) {
        this.conta = conta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
