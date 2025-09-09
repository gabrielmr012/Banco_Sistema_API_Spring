package com.StudyProject.Rinha_de_BackEnd.models;

import java.time.LocalDateTime; // alterado de java.sql.Time para java.time.LocalDateTime

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ExtratoBancario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")//
    private Integer id;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "data_da_transacao")
    private LocalDateTime data_Da_Transacao; // alterado para LocalDateTime
    @Column(name = "valor_da_transacao", nullable = false)
    private Integer valor_Da_Transacao;
    @Column(name = "tipo_transacao", nullable = false)
    private String tipo_Transacao;
    @Column(name = "descricao")
    private String descricao;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_conta")
    private ContaBancaria conta;

    public ExtratoBancario(){}

    public ExtratoBancario(Integer id, ContaBancaria conta, LocalDateTime data_Da_Transacao, Integer valor_Da_Transacao, String tipo_transacao, String descricao){
        this.id = id;
        this.conta = conta;
        this.data_Da_Transacao = data_Da_Transacao;
        this.valor_Da_Transacao = valor_Da_Transacao;
        this.tipo_Transacao = tipo_transacao;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getData_Da_Transacao() {
        return data_Da_Transacao;
    }

    public void setData_Da_Transacao(LocalDateTime data_Da_Transacao) {
        this.data_Da_Transacao = data_Da_Transacao;
    }

    public Integer getValor_Da_Transacao() {
        return valor_Da_Transacao;
    }

    public void setValor_Da_Transacao(Integer valor_Da_Transacao) {
        this.valor_Da_Transacao = valor_Da_Transacao;
    }

    public String getTipo_Transacao() {
        return tipo_Transacao;
    }

    public void setTipo_Transacao(String tipo_Transacao) {
        this.tipo_Transacao = tipo_Transacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ContaBancaria getConta() {
        return conta;
    }

    public void setConta(ContaBancaria conta) {
        this.conta = conta;
    }

}
