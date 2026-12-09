package com.ds.behavioral.strategy;

import java.math.BigDecimal;
// Classe original antes da utilização do padrão Strategy
public class PedidoOLD {
    private BigDecimal valor;

    public BigDecimal getValor() {
        return this.valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal calculaFreteComum() {
        return this.valor.multiply(new BigDecimal("0.05"));
    }

    public BigDecimal calculaFreteExpress() {
        return this.valor.multiply(new BigDecimal("0.01"));
    }
}
