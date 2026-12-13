package com.ds.structural.decorator;

import java.math.BigDecimal;

public abstract class AcrescimoDecorator extends Pizza {

    protected Pizza pizza;

    public AcrescimoDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public abstract String getDescricao();

    @Override
    public abstract  BigDecimal getPreco();
}
