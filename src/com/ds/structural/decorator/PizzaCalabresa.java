package com.ds.structural.decorator;

import java.math.BigDecimal;

public class PizzaCalabresa extends Pizza {

    public PizzaCalabresa() {
        this.descricao = "Deliciosa pizza de calabresa";
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public BigDecimal getPreco() {
        return new BigDecimal("25.00");
    }
}
