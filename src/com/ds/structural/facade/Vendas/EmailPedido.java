package com.ds.structural.facade.Vendas;

public class EmailPedido {
    private Pedido pedido;

    public EmailPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void enviarEmail(String mensagem){
        System.out.printf("E-mail enviado para %s \n", this.pedido.getConsumidor().getEmail());
        System.out.printf("Mensagem: %s \n", mensagem);
    }
}
