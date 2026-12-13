package com.ds.structural.decorator;

import java.math.BigDecimal;

public abstract class Pizza {
    protected String descricao = "Descrição não definida";
    protected BigDecimal preco;


    public abstract String getDescricao();

    public abstract  BigDecimal getPreco();


}
