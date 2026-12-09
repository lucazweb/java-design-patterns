package com.ds.behavioral.strategy;

import java.math.BigDecimal;

public class PedidoMoveis extends Pedido {
    private String nomeSetor;

    public PedidoMoveis(){
        this.nomeSetor = "Móveis";
    }

    public String getNomeSetor() {
        return nomeSetor;
    }
}
