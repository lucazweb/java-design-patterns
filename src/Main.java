import com.ds.behavioral.observer.*;
import com.ds.behavioral.state.Pedido;
import com.ds.behavioral.strategy.*;
import com.ds.behavioral.template_method.Gateway;
import com.ds.behavioral.template_method.PagamentoCredito;
import com.ds.behavioral.template_method.PagamentoDebito;
import com.ds.behavioral.template_method.PagamentoDinheiro;
import com.ds.creational.singleton.MySql;
import com.ds.structural.adapter.Cobranca;
import com.ds.structural.adapter.PagFacilAdapter;
import com.ds.structural.adapter.Terceiros.PagFacil;
import com.ds.structural.adapter.Terceiros.TopPagamentos;
import com.ds.structural.adapter.TopPagamentosAdapter;
import com.ds.structural.bridge.*;
import com.ds.structural.bridge.Email;
import com.ds.structural.decorator.BordaRequeijao;
import com.ds.structural.decorator.MassaIntegral;
import com.ds.structural.decorator.PizzaQueijo;
import com.ds.structural.facade.Consumidor;
import com.ds.structural.facade.Produto;
import com.ds.structural.facade.Vendas.VendaFacade;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) throws Exception {

        /* COMPORTAMENTAIS */
           /* strategy(); */
           /* templateMethod(); */
            /* observer(); */
            /*  state(); */

        /* ESTRUTURAIS */
            /* facade(); */
            /* bridge(); */
            /* decorator(); */
            adapter();

        /* CRIACIONAIS */
        /* singleton(); */;
    }

    private static void strategy() throws Exception {
        /*
         * Padrão Comportamental Strategy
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
         * Padrão Estrutural Facade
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

    private static void singleton() {
        /* Padrão Criacional Singleton
        *  Considerado um padrão Antipattern
        *  Viola o SOLID SRP, pois acumula também a responsabilidade pela própria instância
        *  Quando deve existir apenas uma instância de classe, devemos usar esse padrão
        * */

        MySql database1 = MySql.getInstance();

        String query = "CREATE TABLE usuario (" +
                            "id INT(11) AUTO_INCREMENT PRIMARY KEY," +
                            "nome VARCHAR(100) NOT_NULL," +
                            "email VARCHAR(60)," +
                            "senha VARCHAR(100)" +
                        ");";

        database1.executeQuery(query);
        System.out.println("====== BANCO DE DADOS MYSQL1 ====== \n");
        database1.info();

        MySql database2 = MySql.getInstance();
        System.out.println("====== BANCO DE DADOS MYSQL2 ====== \n");
        database2.info();

        System.out.println("====== MUDAR USUÁRIO BANCO DE DADOS MYSQL1 ====== \n");
        database1.setUser("dbadmin");

        System.out.println("====== BANCO DE DADOS MYSQL1 ====== \n");
        database1.info();

        System.out.println("====== BANCO DE DADOS MYSQL2 ====== \n");
        database2.info();
    }

    private static void bridge() {
        /*
         * Padrão Estrtrutural Bridge
         * Desacopla uma abstração de sua implementação, ou seja, permitie dividir uma classe grande
         * ou um conjunto de classes diretamente ligadas em duas hierarquias separadas, deste modo as duas
         * hierarquias podem variar de forma independente
         *
         * Quando se deseja evitar uma ligação permanente entre uma abstração e a sua implementação
         * Quando uma mudança na implementação não deve causar impacto no cliente; #
         * Quando existe uma proliferação de classes
         *
         */

        CanalDeEnvioInterface canalEmail = new Email();
        CanalDeEnvioInterface canalSMS = new SMS();

        MensagemAdmin mensagemAdmin = new MensagemAdmin(canalEmail);
        mensagemAdmin.setAssunto("Primeira mensagem");
        mensagemAdmin.setMensagem("Olá usuário");
        mensagemAdmin.enviar();

        MensagemUsuario mensagemUser = new MensagemUsuario(canalEmail);
        mensagemUser.setAssunto("Primeira mensagem");
        mensagemUser.setMensagem("Olá Administrador");
        mensagemUser.enviar();

        MensagemAdmin mensagemAdminSMS = new MensagemAdmin(canalSMS);
        mensagemAdminSMS.setAssunto("Primeira mensagem");
        mensagemAdminSMS.setMensagem("Olá usuário");
        mensagemAdminSMS.enviar();

    }

    private static void decorator() {
        /* Padrão Decorator
         *
         * Quando for necessário adicionar comportamentos a objetos individuais de forma dinâmica a transparente
         * Ao implementar comportamentos que podem ser fundamentais para determinados objetos e ao mesmo tempo
         *  desnecessários ou inapropriados a outros
         *
         * Quando um grande número de extensões produziria uma grande quantidade de subclasses para suportar todas
         *  as combinações de comportamentos possíveis. Ou quando uma definição de classe estiver oculta ou indisponível
         *  para subclassificação.
         */

        PizzaQueijo pizzaQueijo = new PizzaQueijo();
        System.out.printf("Descrição: %s \n", pizzaQueijo.getDescricao());
        System.out.printf("Preço R$: %s \n \n", pizzaQueijo.getPreco());

        var pizzaQueijoBordaRequeijao = new BordaRequeijao(pizzaQueijo);

        System.out.printf("Descrição: %s \n", pizzaQueijoBordaRequeijao.getDescricao());
        System.out.printf("Preço R$: %s \n \n", pizzaQueijoBordaRequeijao.getPreco());

        var pizzaQueijo_BordaRequeijao_MassaIntegral = new MassaIntegral(pizzaQueijoBordaRequeijao);

        System.out.printf("Descrição: %s \n", pizzaQueijo_BordaRequeijao_MassaIntegral.getDescricao());
        System.out.printf("Preço R$: %s \n \n", pizzaQueijo_BordaRequeijao_MassaIntegral.getPreco());


    }

    private static void templateMethod() {
        /* Padrão Comportamental Template Method
        *
        *   O padrão Template Method define o ESQUELETO DE UM ALGORITIMO dentro de um método, transferindo alguns de
        *    de seus passos para subclasses. O Template Method permite que as subclasses redefinam certos passos
        *    de um algoritimo sem alterar a estrutura do mesmo.
        *
        *   Para implementar partes invariantes de um algoritimo apenas uma vez, deixando para as subclasses apenas
        *   a implementação daquilo que pode variar.
        *
        *   Controlar extensões de subclasses, sabendo o que as subclasses devem implementar e até onde devem implemntar
        *
        *   Evitar duplicação de código entre classes comuns;
        * */

        BigDecimal valor = new BigDecimal("1000");
        Gateway gateway = new Gateway();

        System.out.println("Crédito: ");
        PagamentoCredito pagCredito = new PagamentoCredito(valor, gateway);
        pagCredito.realizarCobranca();

        System.out.println("Débito: ");
        PagamentoDebito pagDebito = new PagamentoDebito(valor, gateway);
        pagDebito.realizarCobranca();

        System.out.println("Dinheiro: ");
        PagamentoDinheiro pagDinheiro = new PagamentoDinheiro(valor, gateway);
        pagDinheiro.realizarCobranca();
    }

    private static void observer() {
        /*
         * Padrão comportamental OBSERVER
         *  O Observer é um padrão de projeto de software que define uma dependência um-para-muitos entre objetos
         *   de modo que quando um objeto muda seu estado, todos seus DEPENDENTES são NOTIFICADOS e ATUALIZADOS
         *   automaticamente.
         *
         *  Quando uma abstração tem dois aspectos, um depende do outro, é necessário que eles possam variar e serem
         *  reutilizados independentemente
         *
         *  Quando uma alteração de um objeto requer a alteração de outros, e não se conhece quantos objetos precisam
         *  ser alterados
         *
         *  Quando um objeto deve ser capaz de notificar outros objetos sem os conhecer, ou seja, tais objetos não podem
         *  ser fortemente acoplados
         *
         *  Suporte para comunicação via Broadcast
         */

        Newsletter newsletter = new Newsletter();
        Funcionario funcionario1 = new Funcionario("Lucas", "luczfun@gmail.com", newsletter);
        Funcionario funcionario2 = new Funcionario("Lucas", "func2@gmail.com", newsletter);

        Cliente cliente1 = new Cliente("Cliente 1", "cliente1@gmail.com", newsletter);

        Parceiro parceiro1 = new Parceiro("Parceiro1", "parceiro1@gmail.com", newsletter);

        Fornecedor fornecedor1 = new Fornecedor("Fornecedor1", "fornecedor1@gmail.com", newsletter);
        Fornecedor fornecedor2 = new Fornecedor("Fornecedor2", "fornecedor1@gmail.com", newsletter);

        newsletter.addMensagem("Primeira mensagem");
        System.out.println("### --------------------------------------------------------------------------- \n");

        newsletter.registerObserver(funcionario2);

    }

    private static void state() {
        /*
         *  Padrão comportamental STATE
         *
         *  O padrão STATE permite que um objeto ALTERE O SEU COMPORTAMENTO quando o seu estado interno muda.
         *  O objeto parecerá ter mudado de classe.
         *
         *  Quando o comportamento de um objeto depender de seu estado interno, e com base nele mu dar seu comportamento
         *  em tempo de execução
         *
         *  Quando operações possuírem instruções condicionais garndes que dependam do estado interno do objeto;
         *
         */

        Pedido pedido = new Pedido();
        pedido.realizarPagamento();
        pedido.despacharPedido();

    }

    private static void adapter() {
        /*
         *  Padrão Estrutural ADAPTER
         *  O Padrão Adapter converte a interface de uma classe para outra interface que o cliente esperar encontrar;
         *  O Adaptador permite que classes com interfaces incopatíveis trabalhem juntas.
         *
         *  Quando existe a necessidade de utilizar uma classe existente e sua interface é diferente do esperado.
         *
         *  Quando se deseja criar uma classe reutilizável que coopera com classes não relacionadas a ela
         *
         *  Quando é necessário usar várias subclasses existentes, mas é impraticável adaptar sua interface
         *  => Criando um adaptador para a superclasse, tambem se aplica a subclasse
         */

        PagFacil pagFacil = new PagFacil();
        PagFacilAdapter pagFacilAdapter = new PagFacilAdapter(pagFacil);
        TopPagamentos topPagamentos = new TopPagamentos();
        TopPagamentosAdapter topPagamentosAdapter = new TopPagamentosAdapter(topPagamentos);


        Cobranca cobranca = new Cobranca(pagFacilAdapter);

        cobranca.setValor(new BigDecimal("100"));
        cobranca.setParcelas(3);
        cobranca.setNumeroCartao("345349034054443");
        cobranca.setCVV("123");

        if (cobranca.realizarPagamento()) {
            System.out.println("Realizado com Sucesso \n");
        } else {
            System.out.println("Erro no pagamento \n");
        }

        // Mudando o gateway para TopPagamentos

        cobranca.setGateway(topPagamentosAdapter);
        cobranca.setValor(new BigDecimal("100"));
        cobranca.setParcelas(3);
        cobranca.setNumeroCartao("345349034054443");
        cobranca.setCVV("123");

        if (cobranca.realizarPagamento()) {
            System.out.println("Realizado com Sucesso \n");
        } else {
            System.out.println("Erro no pagamento \n");
        }

    }

}