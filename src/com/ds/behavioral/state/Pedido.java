package com.ds.behavioral.state;

public class Pedido {
    private State aguardandoPagamento;
    private State pago;
    private State cancelado;
    private State enviado;

    private State estadoAtual;

    public Pedido() {
        this.aguardandoPagamento = new AguardandoPagamentoState(this);
        this.pago = new PagoState(this);
        this.cancelado = new CanceladoState(this);
        this.enviado = new EnviadoState(this);

        this.estadoAtual = this.aguardandoPagamento;
    }

    public void realizarPagamento() {
        this.estadoAtual.sucessoAoPagar();
    }

    public void cancelarPedido() {
       this.estadoAtual.cancelarPedido();
    }

    public void despacharPedido() {
       this.estadoAtual.despacharPedido();
    }

    public void setEstadoAtual(State estado) {
        this.estadoAtual = estado;
    }

    public State getAguardandoPagamento() {
        return aguardandoPagamento;
    }

    public void setAguardandoPagamento(State aguardandoPagamento) {
        this.aguardandoPagamento = aguardandoPagamento;
    }

    public State getPago() {
        return pago;
    }

    public void setPago(State pago) {
        this.pago = pago;
    }

    public State getCancelado() {
        return cancelado;
    }

    public void setCancelado(State cancelado) {
        this.cancelado = cancelado;
    }

    public State getEnviado() {
        return enviado;
    }

    public void setEnviado(State enviado) {
        this.enviado = enviado;
    }

}
