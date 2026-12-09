package com.ds.behavioral.strategy;

import java.math.BigDecimal;

public interface Frete {
    public BigDecimal calcula(BigDecimal valorPedido);
}
