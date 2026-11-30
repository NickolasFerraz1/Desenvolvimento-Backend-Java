package br.edu.infnet.app;

public class Devolucao implements Rastreavel {
    private String codigo;

    public Devolucao(String codigo) {
        this.codigo = codigo;

    }

    public void imprimir() {
        System.out.println("Devolução: " + this.codigo);
    }

    @Override
    public String obterStatusAtual() {
        return "Devolução - Realizada";
    }

    @Override
    public void emitir() {
        System.out.println("Devolução: " + this.codigo);
    }

}
