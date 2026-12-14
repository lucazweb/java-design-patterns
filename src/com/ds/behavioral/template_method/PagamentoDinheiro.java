package com.ds.behavioral.template_method;

import java.math.BigDecimal;

public class PagamentoDinheiro extends Pagamento {

    public PagamentoDinheiro(BigDecimal valor, Gateway gateway) {
        super(valor, gateway);
    }


    // Calcula o desconto
    public BigDecimal calcularDesconto() {
        // Retorna o valor do pagamento com desconto de 5%;
        return this.valor.multiply(new BigDecimal("0.1"));
    }

}
