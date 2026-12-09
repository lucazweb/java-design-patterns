package com.ds.behavioral.strategy;

import java.math.BigDecimal;

public class PedidoEletronicos extends Pedido {
    private String nomeSetor;

    public PedidoEletronicos() {
        this.nomeSetor = "Eletrônicos";
    }

    public String getNomeSetor() {
        return nomeSetor;
    }


}
