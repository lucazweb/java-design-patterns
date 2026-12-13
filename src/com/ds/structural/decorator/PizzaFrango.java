package com.ds.structural.decorator;

import java.math.BigDecimal;

public class PizzaFrango extends Pizza {
    public PizzaFrango() {
        this.descricao = "Deliciosa pizza de frango";
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public BigDecimal getPreco() {
        return new BigDecimal("19.00");
    }
}
