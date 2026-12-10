import com.ds.behavioral.strategy.*;
import com.ds.structural.facade.Consumidor;
import com.ds.structural.facade.Produto;
import com.ds.structural.facade.Vendas.EmailPedido;
import com.ds.structural.facade.Vendas.PagamentoBoleto;
import com.ds.structural.facade.Vendas.Pedido;
import com.ds.structural.facade.Vendas.VendaFacade;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) throws Exception {

        /* COMPORTAMENTAIS */
           /* strategy(); */

        /* ESTRUTURAIS */
            facade();
    }

    private static void strategy() throws Exception {
        /*
         * Padrão Comportamental Strategy ==============================================================================
         * Quando muitras classes fazem a mesma coisa de forma diferente
         * Quando se necessita de variantes de um algoritimo
         * Quando é necessário evitar a exposição de dados ou algorítmos sensíveis
         * Remoção de operadores condicionais que determinam o comportamento do algoritimo com base em objetos diferentes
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
    }

    private static void facade() {
        /*
         * Padrão Estrutural Facade ====================================================================================
         * Quando é necessário fornecer uma interface simples para um subsistema complexo
         * Diminui o acoplamento entre classes do subsistema, quando existe muita dependência entre as classes
         * Quando se deseja estruturar subsistemas em camadas, uma Facade define o ponto de entreda para cada nível
         */

        // criação do consumidor
        Consumidor consumidor = new Consumidor("Lucas Santos", "12256665546", "lucazweb.dev@gmail.com");

        // Utilizando o Padrão Facade
        VendaFacade vendaFacade = new VendaFacade(consumidor);


        // criação de produtos
        Produto produto1 = new Produto("Mouse Logitech", "Mose Bluetooth", new BigDecimal("45"));
        Produto produto2 = new Produto("IPhone Pro Max", "Iphone modelo novo", new BigDecimal("5245"));
        Produto produto3 = new Produto("TV Samsung", "Televisor", new BigDecimal("845"));

        vendaFacade.addProduto(produto1);
        vendaFacade.addProduto(produto2);
        vendaFacade.addProduto(produto3);

        vendaFacade.pedidoBoleto();
        vendaFacade.pedidoCredito();

        /* ==== processo de venda anterior ao padrão Facade ====

        Pedido pedido = new Pedido(consumidor);
        pedido.addProduto(produto1);
        pedido.addProduto(produto2);
        pedido.addProduto(produto3);


        // pagamento com boleto
        PagamentoBoleto pagamento = new PagamentoBoleto(pedido);
        EmailPedido email = new EmailPedido(pedido);
         */

    }

}