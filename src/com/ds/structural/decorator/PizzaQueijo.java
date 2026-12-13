package com.ds.structural.decorator;

import java.math.BigDecimal;

public class PizzaQueijo extends Pizza {

    public PizzaQueijo() {
        this.descricao = "Deliciosa pizza de queijo";
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public BigDecimal getPreco() {
        return new BigDecimal("22.00");
    }
}
