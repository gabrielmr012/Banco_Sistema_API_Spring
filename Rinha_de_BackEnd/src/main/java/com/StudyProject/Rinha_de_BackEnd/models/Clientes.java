package com.StudyProject.Rinha_de_BackEnd.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer id_Cliente; //Chave Primária
    @Column(name = "nome", nullable = false)
    private String nome;
    @OneToOne(mappedBy = "cliente")//está dizendo onde o relacionamento esta sendo mapeado
    private ContaBancaria conta;
    
    public Clientes(){}

    public Clientes(Integer id_Cliente, String nome, ContaBancaria conta){
        this.id_Cliente = id_Cliente;
        this.nome = nome; 
        this.conta = conta;
    }

    public Integer getId_Cliente() {
        return id_Cliente;
    }

    public void setId_Cliente(Integer id_Cliente) {
        this.id_Cliente = id_Cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ContaBancaria getConta() {
        return conta;
    }

    public void setConta(ContaBancaria conta) {
        this.conta = conta;
    }

}
