import com.ds.behavioral.strategy.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) throws Exception {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        strategy();
    }

    private static void strategy() throws Exception {
        /***
         * Padrão Strategy
         * => Quando muitras classes fazem a mesma coisa de forma diferente
         * => Quando se necessita de variantes de um algoritimo
         * => Quando é necessário evitar a exposição de dados ou algorítmos sensíveis
         * => Remoção de operadores condicionais que determinam o comportamento do algoritimo com base em objetos diferentes
         *
         */


        FreteComum freteComum = new FreteComum();
        FreteExpresso freteExpresso = new FreteExpresso();

        System.out.println("------- Pedido Eletrônicos ------ \n");
        PedidoEletronicos pedidoEletronicos = new PedidoEletronicos();
        pedidoEletronicos.setValor(new BigDecimal("100"));
        pedidoEletronicos.setTipoFrete(freteComum);

        System.out.printf("Frete Comum: R$ %s \n", pedidoEletronicos.calculaFrete());
        pedidoEletronicos.setTipoFrete(freteExpresso);
        System.out.printf("Frete Expresso: R$ %s \n", pedidoEletronicos.calculaFrete());

        System.out.println("------- Pedido Móveis ------ \n");
        PedidoMoveis pedidoMoveis = new PedidoMoveis();
        pedidoMoveis.setValor(new BigDecimal("300"));;
        pedidoMoveis.setTipoFrete(freteComum);
        System.out.printf("Frete Comum: R$ %s \n", pedidoMoveis.calculaFrete());
//        System.out.printf("Frete Expresso: R$ %s \n", pedidoMoveis.calculaFreteExpress());

    }

}