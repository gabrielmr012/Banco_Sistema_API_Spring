package com.StudyProject.Rinha_de_BackEnd.logics.interfaces;

public interface Operacoes {
    
    public Integer transacao_C_Depositar(Integer saldo_atual, Integer depósito);
    public Integer transacao_D_Saque(Integer saldo_atual, Integer valor_Do_Saque);

}
