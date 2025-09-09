package com.StudyProject.Rinha_de_BackEnd.dtos;

import java.time.LocalDateTime;

import com.StudyProject.Rinha_de_BackEnd.models.ExtratoBancario;
import com.fasterxml.jackson.annotation.JsonFormat;


public class ExtratoDto {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime data_Da_Transacao;
    private Integer valor_Da_Transacao;
    private String tipo_Da_Transacao;
    private String descricao;
    private ContaBancariaDto contaDto;

    public ExtratoDto(){}

    public ExtratoDto(ExtratoBancario extrato){
        this.data_Da_Transacao = extrato.getData_Da_Transacao();
        this.valor_Da_Transacao = extrato.getValor_Da_Transacao();
        this.tipo_Da_Transacao = extrato.getTipo_Transacao();
        this.descricao = extrato.getDescricao();
        this.contaDto = extrato.getConta() != null ? new ContaBancariaDto(extrato.getConta()) : null;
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

    public String getTipo_Da_Transacao() {
        return tipo_Da_Transacao;
    }

    public void setTipo_Da_Transacao(String tipo_Da_Transacao) {
        this.tipo_Da_Transacao = tipo_Da_Transacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ContaBancariaDto getContaDto() {
        return contaDto;
    }

    public void setContaDto(ContaBancariaDto contaDto) {
        this.contaDto = contaDto;
    }
    
}
