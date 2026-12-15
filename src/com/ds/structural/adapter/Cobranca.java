package com.ds.structural.adapter;

import java.math.BigDecimal;

public class Cobranca {
    private Gateway gateway;

    public Cobranca(Gateway gateway){
        this.gateway = gateway;
    }

    public void setGateway(Gateway gateway) {
        this.gateway = gateway;
    }

    public void setValor(BigDecimal valor) {
        this.gateway.setValor(valor);
    }

    public void setParcelas(int parcelas) {
        this.gateway.setParcelas(parcelas);
    }

    public void setNumeroCartao(String numeroCartao) {
        this.gateway.setNumeroCartao(numeroCartao);
    }

    public void setCVV(String cvv) {
        this.gateway.setCVV(cvv);
    }


    public boolean realizarPagamento() {
        if (this.gateway.validarCartao()) {
            return this.gateway.realizarPagamento();
        }
        return false;
    }
}
