package com.ds.behavioral.state;

public class AguardandoPagamentoState implements State {

    private Pedido pedido;

    public AguardandoPagamentoState(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void sucessoAoPagar() {
        try {
            this.pedido.setEstadoAtual(this.pedido.getPago());
            System.out.println("Pedido pago com sucesso");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public void despacharPedido()  {
        System.out.println("Operação não suportada \n");
        System.out.println("O pedido ainda não foi pago \n");
    }

    @Override
    public void cancelarPedido() {
        this.pedido.setEstadoAtual(this.pedido.getCancelado());
    }


}
