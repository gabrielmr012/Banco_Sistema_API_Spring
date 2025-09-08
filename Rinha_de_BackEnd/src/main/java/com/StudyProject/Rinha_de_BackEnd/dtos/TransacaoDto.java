package com.StudyProject.Rinha_de_BackEnd.dtos;

public class TransacaoDto {

    private Integer valor;
    private String tipo; 
    private String descricao;

    public TransacaoDto(){}

    public TransacaoDto(Integer valor, String tipo, String descricao){
        this.valor = valor;
        this.tipo = tipo;
        this.descricao = descricao;
    }
    
    public Integer getValor() {
        return valor;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

}
