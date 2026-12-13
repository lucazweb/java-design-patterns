package com.ds.structural.decorator;

import java.math.BigDecimal;

public class MassaIntegral extends AcrescimoDecorator {
    public MassaIntegral(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return this.pizza.getDescricao() + " + Massa Integral";
    }

    @Override
    public BigDecimal getPreco() {
        return this.pizza.getPreco().add(new BigDecimal("5.0"));
    }
}
