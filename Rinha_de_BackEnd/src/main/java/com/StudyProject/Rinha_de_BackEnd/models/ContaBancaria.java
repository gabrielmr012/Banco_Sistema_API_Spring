package com.StudyProject.Rinha_de_BackEnd.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class ContaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_num_conta")
    private Integer idContaB;
    @OneToOne
    @JoinColumn(name = "id_Cliente")
    private Clientes cliente;// chave extrangeira q aponta pra Cliente
    @Column(nullable = false)
    private Integer saldo_Atual;
    @Column(nullable = false)
    private Integer limite_Da_Conta;
    @OneToMany(mappedBy = "conta")
    private List<ExtratoBancario> extrato;

    public ContaBancaria(){}

    public ContaBancaria(Integer idContaB, Clientes cliente, Integer saldo_Atual, Integer limite_Da_Conta){
        this.idContaB = idContaB;
        this.cliente = cliente;
        this.saldo_Atual = saldo_Atual;
        this.limite_Da_Conta = limite_Da_Conta;
    }

    public Integer getIdContaB() {
        return idContaB;
    }

    public void setIdContaB(Integer id_ContaB) {
        this.idContaB = id_ContaB;
    }

    public Clientes getCliente() {
        return cliente;
    }

    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }

    public Integer getLimite_Da_Conta() {
        return limite_Da_Conta;
    }

    public void setLimite_Da_Conta(Integer limite_Da_Conta) {
        this.limite_Da_Conta = limite_Da_Conta;
    }

    public Integer getSaldo_Atual() {
        return saldo_Atual;
    }

    public void setSaldo_Atual(Integer saldo_Atual) {
        this.saldo_Atual = saldo_Atual;
    }

}
