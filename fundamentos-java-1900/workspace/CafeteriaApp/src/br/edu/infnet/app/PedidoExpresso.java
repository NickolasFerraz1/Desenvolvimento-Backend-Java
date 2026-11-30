package br.edu.infnet.app;

public class PedidoExpresso extends Pedido {
    private double taxaUrgencia;

    //Pedido(String codigo, String cliente, int quantidade, double valor)
    //usando o super, vamos aproveitar esse contrutor da classe mãe para inicializar os atributos herdados
    public PedidoExpresso(String codigo, String cliente, int quantidade, double valor, Prioridade prioridade, Endereco endereco) {
        super(codigo, cliente, quantidade, valor);
        this.setPrioridade(prioridade);
        this.setEndereco(endereco);
        
    }

    public PedidoExpresso(String codigo, String cliente, int quantidade, double valor, Prioridade prioridade, Endereco endereco, double taxaUrgencia) {
        this(codigo, cliente, quantidade, valor, prioridade, endereco);
        this.taxaUrgencia = taxaUrgencia;
    }
    
    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }
    public void setTaxaUrgencia(double taxaUrgencia) {
        this.taxaUrgencia = taxaUrgencia;
    }

    // @ é anotação, nesse caso estamos sobrescrevendo o método imprimir da classe mãe Pedido
    @Override 
    public void imprimir() {
        double custoTotal = this.calcularCustoTotal();
        System.out.println("Custo Total: R$ " + custoTotal);
        super.imprimir();
    }    

    //Se você chamar o método calcularCustoTotal() de um objeto do tipo PedidoExpresso, ele vai executar esse método sobrescrito, que inclui a taxa de urgência no cálculo do custo total. 
    //Se você chamar o mesmo método de um objeto do tipo Pedido, ele vai executar o método da classe mãe, que não inclui a taxa de urgência.
    //O método da filha tem prioridade sobre o método da mãe (se for chamado de um objeto da filha), ou seja, ele sobrescreve o método da mãe. Isso é um exemplo de polimorfismo em Java.

    @Override 
    public double calcularCustoTotal() {

        return getValor() + taxaUrgencia;
    }

    @Override
    public String obterStatusAtual() {
        return "Pedido Expresso - Em andamento";
    }

    @Override
    public void emitir() {
        System.out.println("Pedido expresso: " + this.getCodigo());
    }
}
