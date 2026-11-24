package br.edu.infnet.testes;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;
import br.edu.infnet.app.Endereco;

public class PedidoExpressoTeste {
    public static void main(String[] args) {

        // Criação de um pedido normal
        //Pedido pedidoNormal = new Pedido("PN1234", "Ana Souza", 5, 100.00);
        // pedidoNormal.setPrioridade(Prioridade.PADRAO);
        // pedidoNormal.setEndereco(new Endereco("Rua A", "Cidade X", "12345-678"));
        // pedidoNormal.imprimir();

        // Criação de um pedido padrão
        PedidoPadrao padrao = new PedidoPadrao("PP1234", "Maria Oliveira", 3, 75.00);
        padrao.imprimir();
        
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
    }
}
