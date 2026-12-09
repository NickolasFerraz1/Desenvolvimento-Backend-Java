package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.List;

import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class ColecoesTeste {
    public static void main(String[] args) {

        Pedido p1 = new PedidoPadrao("PED001", "Cliente 1", 100, 25);
        p1.setPrioridade(Prioridade.URGENTE);
        
        Pedido p2 = new PedidoPadrao("PED002", "Cliente 2", 200, 50);
        p2.setPrioridade(Prioridade.URGENTE);

        Pedido p3 = new PedidoExpresso("PED003", "Cliente 3", 5, 30, Prioridade.PADRAO, null);

        //array - vetor
        Pedido[] pedidos = new Pedido[5];

        pedidos[0] = p1;
        pedidos[1] = p2;
        pedidos[2] = p3;

        System.out.println("Quantidade de Pedidos no Array: " + pedidos.length);

        for(Pedido pedido : pedidos) {
            System.out.println(pedido);
        }

        pedidos[1] = null; //forma de conseguir remover um objeto do array

        System.out.println("PRIMEIRO OBJETO - ARRAY: " + pedidos[0]);
        //collection - arraylist
        List<Pedido> listaPedidos = new ArrayList<Pedido>();
        listaPedidos.add(p1);
        listaPedidos.add(p2);
        listaPedidos.add(p3);

        // listaPedidos.removeLast(); //forma de conseguir remover um objeto do arraylist
        // listaPedidos.removeFirst(); //forma de conseguir remover um objeto do arraylist
        listaPedidos.remove(p2); //forma de conseguir remover um objeto do arraylist

        System.out.println("Quantidade de Pedidos na Lista: " + listaPedidos.size());
    
        for(Pedido pedido : listaPedidos) {
            System.out.println("Código: " + pedido.getCodigo());
        }

        System.out.println("PRIMEIRO OBJETO - ARRAY LIST: " + listaPedidos.get(0));
    }
}
