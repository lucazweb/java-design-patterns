package com.ds.structural.facade.Vendas;

import com.ds.structural.facade.Consumidor;
import com.ds.structural.facade.Produto;

public class VendaFacade {
    private Pedido pedido;
    private Pagamento pagamento;
    private EmailPedido email;

    public VendaFacade(Consumidor consumidor) {
        this.pedido = new Pedido(consumidor);
        this.email = new EmailPedido(pedido);
    }

    public void addProduto(Produto produto){
        this.pedido.addProduto(produto);
    }

    public void pedidoCredito() {
        this.pagamento = new PagamentoCredito(pedido);
        // Simulando pagamento crédito
        if (pagamento.realizarPagamento()) {
            email.enviarEmail("Pagamento realizado com sucesso via crédito");
        } else {
            email.enviarEmail("Falha no pagamento com crédito");
        }
    }

    public void pedidoBoleto() {
        this.pagamento = new PagamentoBoleto(pedido);
        // Simulando pagamento boleto
        if (pagamento.realizarPagamento()) {
            email.enviarEmail("Pagamento realizado com sucesso via boleto");
        } else {
            email.enviarEmail("Falha no pagamento do boleto");
        }
    }
}
