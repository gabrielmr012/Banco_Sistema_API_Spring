package com.StudyProject.Rinha_de_BackEnd.logics;

import com.StudyProject.Rinha_de_BackEnd.logics.interfaces.Operacoes;

public class Transacao implements Operacoes {

    
    public Integer transacao_C_Depositar(Integer saldo_atual, Integer depósito){
        Integer saldo_final = saldo_atual + depósito;
        return saldo_final;
    }

    public Integer transacao_D_Saque(Integer saldo_atual, Integer valor_Do_Saque){
        Integer saldo_final = saldo_atual - valor_Do_Saque;
        return saldo_final;
    }


}
