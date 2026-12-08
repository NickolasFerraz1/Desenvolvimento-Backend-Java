package br.edu.infnet.testes;

public class MatrizTeste {

    public static void main (String[] args) {
        
        System.out.println("MATRIZ");
        System.out.println();

        String[] codigos = {"PED001", "PED002", "PED003", "PED004", "PED005", "PED006", "PED007", "PED008", "PED009", "PED010"};

        String[][] armazenamento = {
            {"PED001", "PED005", "PED010"},
            {"PED020", "PED025", "PED030"},
            {"PED040", "PED045", "PED050"}
        };
        
        //SETOR A: 
            // "PED001", "PED005", "PED010"
        //SETOR B: 
            // "PED020", "PED025", "PED030"
        //SETOR C: 
            // "PED040", "PED045", "PED050"

        for(int linha = 0; linha < armazenamento.length; linha++) {
            for(int coluna = 0; coluna < armazenamento[linha].length; coluna++) {
                System.out.print("CODIGO: " + armazenamento[linha][coluna] + " ");
                System.out.println();
            }
            System.out.println();

        }

        System.out.println("Códigos do pedido: " + codigos[1]);
        System.out.println("Códigos do armazenamento: " + armazenamento[2][2]);
    
        int posicao = buscaBinaria(codigos, "PED008");

        System.out.println("Posição do código no array: " + posicao);
    }

    private static int buscaBinaria(String[] codigos, String codigo) {
        
        int inicio = 0;

        int fim = codigos.length - 1;

        while(inicio <= fim){
            int meio = (inicio + fim) / 2;

            int comparacao = codigo.compareTo(codigos[meio]);

            if(comparacao == 0){
                System.out.println("Código encontrado: " + codigos[meio]);
                return meio;
            } else if(comparacao > 0){
                inicio = meio + 1;
            } else{
                fim = meio - 1;
            }
        }

        return 0;
    }
}
