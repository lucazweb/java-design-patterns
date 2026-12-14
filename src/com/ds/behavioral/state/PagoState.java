package com.ds.behavioral.state;

public class PagoState implements State {
    private Pedido pedido;

    public PagoState(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void sucessoAoPagar() {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido já foi pago e enviado;");
    }

    @Override
    public void despacharPedido() {
        this.pedido.setEstadoAtual(this.pedido.getEnviado());
    }

    @Override
    public void cancelarPedido() {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido já foi pago e enviado;");
    }
}
