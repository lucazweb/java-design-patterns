package com.ds.behavioral.template_method;

import java.math.BigDecimal;

public abstract class Pagamento {
    protected BigDecimal valor;
    protected Gateway gateway;

    public Pagamento(BigDecimal valor, Gateway gateway) {
        this.valor = valor;
        this.gateway = gateway;
    }

    // É o Template Method!
    public boolean realizarCobranca() {
        // Calcula o valor total (Valor do pagamento + taxa - desconto)
        var valorFinal = this.valor.add(this.calcularTaxa().subtract(this.calcularDesconto()));
        // Delega cobrança para o Gateway
        return this.gateway.cobrar(valorFinal);
    }

    public abstract BigDecimal calcularDesconto();

    // Calcula taxa
    public BigDecimal calcularTaxa() {
        // não tem taxa
        return BigDecimal.ZERO;
    }


}
