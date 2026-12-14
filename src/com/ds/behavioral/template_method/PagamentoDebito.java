package com.ds.behavioral.template_method;

import java.math.BigDecimal;

public class PagamentoDebito extends Pagamento {

    public PagamentoDebito(BigDecimal valor, Gateway gateway) {
        super(valor, gateway);
    }

    // Calcula taxa
    public BigDecimal calcularTaxa() {
        // retorna uma taxa
        return new BigDecimal("4");
    }

    // Calcula o desconto
    public BigDecimal calcularDesconto() {
       // Retorna o valor do pagamento com desconto de 5%;
        return this.valor.multiply(new BigDecimal("0.05"));
    }

}
