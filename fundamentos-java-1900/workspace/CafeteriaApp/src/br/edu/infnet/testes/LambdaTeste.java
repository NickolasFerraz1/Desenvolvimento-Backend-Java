package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.List;

import br.edu.infnet.app.CriterioPedido;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class LambdaTeste {
    public static void main(String[] args) {
        System.out.println("LAMBDA");
        System.out.println();

        // Lambda - Expressão Anônima
        // Função que não possui nome, mas possui parâmetros e corpo

        // (parametros) -> { corpo }

        // (parametros) -> expressão

        // (parametro) -> expressão

        // parametro -> expressão

        Pedido p1 = new PedidoPadrao("PED001", "Cliente 1", 100, 25);
        p1.setPrioridade(Prioridade.URGENTE);
        
        Pedido p2 = new PedidoPadrao("PED002", "Cliente 2", 200, 50);
        p2.setPrioridade(Prioridade.URGENTE);

        Pedido p3 = new PedidoExpresso("PED003", "Cliente 3", 5, 30, Prioridade.PADRAO, null);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(p1);
        pedidos.add(p2);
        pedidos.add(p3);

        List<Pedido> aMinhaLista = new ArrayList<>();

        CriterioPedido criterioUrgente = pedido -> pedido.getPrioridade() == Prioridade.URGENTE;        
        
        aMinhaLista = filtrar(pedidos, criterioUrgente);
        for (Pedido pedido : aMinhaLista) {
            System.out.println("Pedido " + pedido.getCodigo() + " é urgente ");
        }

        CriterioPedido criterioValorCaro = pedido -> pedido.getValor() > 28;
        
        aMinhaLista = filtrar(pedidos, criterioValorCaro);

        for (Pedido pedido : aMinhaLista) {
            System.out.println("Pedido " + pedido.getCodigo() + " é caro ");
        }

        CriterioPedido criterioPoucaQtd = pedido -> pedido.getQuantidade() < 10;
  
        aMinhaLista = filtrar(pedidos, criterioPoucaQtd);
  
  
        for (Pedido pedido : aMinhaLista) {
            System.out.println("Pedido " + pedido.getCodigo() + " tem pouca quantidade ");
        }

        List<Pedido> pedidosPadrao = filtrar(pedidos, pedido -> pedido.getPrioridade() == Prioridade.PADRAO);
        
        for (Pedido pedido : pedidosPadrao) {
            System.out.println("Pedido " + pedido.getCodigo() + " é padrão ");
        }
    }

    private static List<Pedido> filtrar(List<Pedido> pedidos, CriterioPedido criterio) {
        
        List<Pedido> pedidosFiltrados = new ArrayList<>();
        for (Pedido pedido : pedidos) {
            if (criterio.testar(pedido)) {
                pedidosFiltrados.add(pedido);
            }
        }
        
        return pedidosFiltrados;
    }
}
