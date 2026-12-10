package com.ds.structural.facade.Vendas;

abstract public class Pagamento {
    protected Pedido pedido;

    public Pagamento(Pedido pedido){
        this.pedido = pedido;
    }

    abstract public Boolean realizarPagamento();
}
