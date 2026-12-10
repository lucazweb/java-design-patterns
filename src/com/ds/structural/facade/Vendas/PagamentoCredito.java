package com.ds.structural.facade.Vendas;

import java.math.BigDecimal;

public class PagamentoCredito extends Pagamento {

    public PagamentoCredito(Pedido pedido) {
        super(pedido);
    }

    @Override
    public Boolean realizarPagamento() {
        // simula pagamento
        if (this.pedido.getValor().compareTo(BigDecimal.ZERO) > 0) {
            return true;
        }
        return false;
    }
}
