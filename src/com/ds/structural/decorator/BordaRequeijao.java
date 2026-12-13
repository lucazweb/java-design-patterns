package com.ds.structural.decorator;

import java.math.BigDecimal;

public class BordaRequeijao extends AcrescimoDecorator {
    public BordaRequeijao(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return this.pizza.getDescricao() + " + Borda de requeijão";
    }

    @Override
    public BigDecimal getPreco() {
        return this.pizza.getPreco().add(new BigDecimal("8.50"));
    }
}
