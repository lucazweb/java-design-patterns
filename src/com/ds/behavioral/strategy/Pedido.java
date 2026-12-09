package com.ds.behavioral.strategy;

import java.math.BigDecimal;

abstract class Pedido {
    private BigDecimal valor;
    private Frete tipoFrete;

    public BigDecimal getValor() {
        return this.valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public void setTipoFrete(Frete frete) {
        this.tipoFrete = frete;
    }

    public BigDecimal calculaFrete() {
        return this.tipoFrete.calcula(this.valor);
    }

}
