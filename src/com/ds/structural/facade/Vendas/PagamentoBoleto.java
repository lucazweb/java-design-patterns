package com.ds.structural.facade.Vendas;

import java.math.BigDecimal;

public class PagamentoBoleto extends Pagamento {

    public PagamentoBoleto(Pedido pedido) {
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
