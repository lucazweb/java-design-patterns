package com.ds.structural.facade.Vendas;

import com.ds.structural.facade.Consumidor;
import com.ds.structural.facade.Produto;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pedido {
    private Consumidor consumidor;
    private ArrayList<Produto> produtos = new ArrayList<>();
    private BigDecimal valor = new BigDecimal("0");

    public Pedido(Consumidor consumidor) {
        this.consumidor = consumidor;
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
        this.valor = this.valor.add(produto.getValor());
    }

    public Consumidor getConsumidor() {
        return consumidor;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
