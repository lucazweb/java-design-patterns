package com.ds.structural.adapter;

import com.ds.structural.adapter.Terceiros.PagFacil;

import java.math.BigDecimal;

public class PagFacilAdapter implements Gateway  {
    private PagFacil pagFacil;

    public PagFacilAdapter(PagFacil pagFacil) {
        this.pagFacil = pagFacil;
    }


    @Override
    public void setValor(BigDecimal valor) {
        this.pagFacil.setValor(valor);
    }

    @Override
    public void setParcelas(int parcelas) {
        this.pagFacil.setParcelas(parcelas);

    }

    @Override
    public void setNumeroCartao(String numeroCartao) {
        this.pagFacil.setNumeroCartao(numeroCartao);
    }

    @Override
    public void setCVV(String cvv) {
        this.pagFacil.setCVV(cvv);
    }

    @Override
    public boolean validarCartao() {
        return this.pagFacil.validarCartao();
    }

    @Override
    public boolean realizarPagamento() {
       return this.pagFacil.realizarPagamento();
    }
}
