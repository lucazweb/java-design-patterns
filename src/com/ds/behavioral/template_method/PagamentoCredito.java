package com.ds.behavioral.template_method;

import java.math.BigDecimal;

public class PagamentoCredito extends Pagamento {

    public PagamentoCredito(BigDecimal valor, Gateway gateway) {
        super(valor, gateway);
    }

    // Calcula taxa
    public BigDecimal calcularTaxa() {
        // retorna uma taxa
        return this.valor.add(new BigDecimal("0.05"));
    }

    // Calcula o desconto
    public BigDecimal calcularDesconto() {
        // Se o valor pago for maior que 300 reais
        if (this.valor.compareTo(new BigDecimal("300")) > 0) {
            // Retorna um desconto de 2% sob o valor do pagamento
            return this.valor.multiply(new BigDecimal("0.02"));
        }
        // Pgamentos de valores menores que 300 reais não possuem desconte.
        return BigDecimal.ZERO;
    }


}
