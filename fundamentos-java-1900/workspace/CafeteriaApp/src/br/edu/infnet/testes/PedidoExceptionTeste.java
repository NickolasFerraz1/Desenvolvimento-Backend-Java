package br.edu.infnet.testes;

import br.edu.infnet.app.PedidoNaoProcessadoException;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Endereco;
import br.edu.infnet.app.HistoricoArquivo;

public class PedidoExceptionTeste {
    public static void main(String[] args) {
        PedidoPadrao padrao = new PedidoPadrao();

        try {
            padrao.setCodigo("ABC-1234");
            padrao.setValor(1);
            padrao.setEndereco(new Endereco("Rua Teste", "Cidade Teste", "12345-678"));
            padrao.processar();

            HistoricoArquivo.registrar("Pedido processado com SUCESSO: " + padrao.getCodigo());
        } catch (PedidoNaoProcessadoException e) {
            System.out.println("[ERRO] " + e.getMessage());
        } finally {
            System.out.println("Processamento do pedido finalizado.");
        }

        // String[] nomes = {"Elberth", "Lins", "Costa"};

        // for (String nome : nomes) {
        //     HistoricoArquivo.registrar(nome);
        // }
    }
}

// checked e unchecked exceptions
// IllegalArgumentException -> herda RuntimeException (unchecked exception)
// PedidoNaoProcessadoException -> herda Exception (checked exception)