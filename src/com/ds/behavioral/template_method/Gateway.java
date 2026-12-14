package com.ds.behavioral.template_method;

import java.math.BigDecimal;
import java.util.Random;

public class Gateway {
    // Simulação de uma cobrança - retorna 'true' ou 'false' de forma randômica
    public boolean cobrar(BigDecimal valor) {
        System.out.printf("R$ %s \n \n ", valor);
        boolean[] respostas = {true, false};
        Random random = new Random();

        return respostas[random.nextInt(2)];
    }
}
