package com.ds.structural.adapter.Terceiros;

import java.math.BigDecimal;

public class TopPagamentos {
    private BigDecimal valor;
    private int parcelas;
    private String numeroCartao;
    private String cvv;

    public void setValorTotal(BigDecimal valor) {
        this.valor = valor;
    }

    public void setQuantidadeParcelas (int parcelas) {
        this.parcelas = parcelas;
    }

    public void setCartao(String numeroCartao, String cvv) {
        this.numeroCartao = numeroCartao;
        this.cvv = cvv;
    }

    public boolean realizarPagamento() {
        System.out.println("Pagamento realizado via TopPagamentos \n");
        return true;
    }
}
