package com.ds.behavioral.state;

public class EnviadoState implements State {

    private Pedido pedido;

    public EnviadoState(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void sucessoAoPagar() {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido já foi pago;");
    }

    @Override
    public void despacharPedido() {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido já foi pago;");
    }

    @Override
    public void cancelarPedido() {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido já foi cancelado");
    }
}

