package br.edu.infnet.testes;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;
import br.edu.infnet.app.Rastreavel;
import br.edu.infnet.app.Devolucao;

public class PedidoExpressoTeste {
    public static void main(String[] args) {

        // Criação de um pedido normal
        //Pedido pedidoNormal = new Pedido("PN1234", "Ana Souza", 5, 100.00);
        // pedidoNormal.setPrioridade(Prioridade.PADRAO);
        // pedidoNormal.setEndereco(new Endereco("Rua A", "Cidade X", "12345-678"));
        // pedidoNormal.imprimir();

        Pedido[] pedidos = new Pedido[2];

        Rastreavel[] rastreaveis = new Rastreavel[3];

        // Criação de um pedido padrão
        PedidoPadrao padrao = new PedidoPadrao("PP1234", "Maria Oliveira", 3, 75.00);
        padrao.imprimir();
        pedidos[0] = padrao;
        rastreaveis[0] = padrao;
        
        // Criação de um pedido expresso com taxa de urgência
        PedidoExpresso pedidoExpresso = new PedidoExpresso(
                "EXP1234",
                "Carlos da Silva",
                10,
                50.00,
                Prioridade.URGENTE,
                null,
                15.00
        );

        // Exibindo informações do pedido expresso
        pedidoExpresso.imprimir();
        pedidos[1] = pedidoExpresso;
        rastreaveis[1] = pedidoExpresso;

        double somaCustoTotal = 0;

        Devolucao devolucao = new Devolucao("DEV5678");
        devolucao.imprimir();
        rastreaveis[2] = devolucao;

        //foreach
        for (Pedido pedido : pedidos) {
            System.out.println("Custo Total do Pedido: R$ " + pedido.calcularCustoTotal());
            somaCustoTotal += pedido.calcularCustoTotal();
        }

        System.out.println("=== Custo Total de Todos os Pedidos: R$" + somaCustoTotal + " ===");
        
        System.out.println();
        System.out.println("=== Rastreáveis ===");
        for (Rastreavel rastreavel : rastreaveis) {
            System.out.println("Status Atual: " + rastreavel.obterStatusAtual());
            rastreavel.emitir();
            System.out.println();
        }
    }
}
