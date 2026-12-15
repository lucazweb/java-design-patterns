package com.ds.structural.adapter;

import java.math.BigDecimal;

public interface Gateway {
    public void setValor(BigDecimal valor);
    public void setParcelas(int parcelas);
    public void setNumeroCartao(String numeroCartao);
    public void setCVV(String cvv);
    public boolean validarCartao();
    public boolean realizarPagamento();
}
