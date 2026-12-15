package com.ds.structural.adapter;

import com.ds.structural.adapter.Terceiros.TopPagamentos;

import java.math.BigDecimal;
import java.util.Optional;

public class TopPagamentosAdapter implements Gateway {
    private TopPagamentos topPagamentos;
    private Optional<String> numeroCartao;
    private Optional<String> cvv;

    public TopPagamentosAdapter(TopPagamentos topPagamentos) {
        this.topPagamentos = topPagamentos;
    }

    @Override
    public void setValor(BigDecimal valor) {
        this.topPagamentos.setValorTotal(valor);
    }

    @Override
    public void setParcelas(int parcelas) {
        this.topPagamentos.setQuantidadeParcelas(parcelas);
    }

    @Override
    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = Optional.ofNullable(numeroCartao);
        if (this.cvv != null & this.numeroCartao != null) {
            this.topPagamentos.setCartao(this.numeroCartao.get(), this.cvv.get());
        }
    }

    @Override
    public void setCVV(String cvv) {
        this.cvv = Optional.ofNullable(cvv);
    }

    @Override
    public boolean validarCartao() {
        return true;
    }

    @Override
    public boolean realizarPagamento() {
        return this.topPagamentos.realizarPagamento();
    }
}
