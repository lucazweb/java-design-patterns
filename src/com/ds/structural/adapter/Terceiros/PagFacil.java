package com.ds.structural.adapter.Terceiros;

import java.math.BigDecimal;

public class PagFacil {
    private BigDecimal valor;
    private int parcelas;
    private String numeroCartao;
    private String cvv;

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public void setCVV (String cvv) {
        this.cvv = cvv;
    }

    public boolean validarCartao() {
        return true;
    }

    public boolean realizarPagamento() {
        System.out.println("Pagamento realizado via PagFacil \n");
        return true;
    }
}
