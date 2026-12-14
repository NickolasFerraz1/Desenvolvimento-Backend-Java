package br.edu.infnet.testes;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MapTeste {
    public static void main(String[] args) {
        System.out.println("MAP");
        System.out.println();

        // K - Key
        // V - Value

        List<String> nomes = new ArrayList<String>();
        nomes.add("Elberth");       // Maricá
        nomes.add("Maria");         // Governador Valadares
        nomes.add("João");          // Nilópolis
        nomes.add("José");          // Belo Horizonte
        nomes.add("Luiz");          // Juiz de Fora
        nomes.add("Wallace");       // Juquitiba
        
        for (String nome : nomes) {
            System.out.println("NOME: " + nome);
        }

        Collections.sort(nomes); // sort - Ordena a lista em ordem alfabética
        System.out.println();
        
        for (String nome : nomes) {
            System.out.println("NOME: " + nome);
        }

        Map<String, String> alunoPorRegiao = new HashMap<String, String>();

        alunoPorRegiao.put("Maricá", "Elberth"); // put - Adiciona um valor associado a uma chave
        alunoPorRegiao.put("Governador Valadares", "Maria");
        alunoPorRegiao.put("Nilópolis", "João");
        alunoPorRegiao.put("Belo Horizonte", "José");
        alunoPorRegiao.put("Juiz de Fora", "Luiz");
        alunoPorRegiao.put("Juquitiba", "Wallace");
    
        int tamanho = alunoPorRegiao.size(); // size - Retorna a quantidade de elementos no Map
        System.out.println();
        System.out.println("Quantidade de elementos no Map: " + tamanho);
        
        System.out.println();
        System.out.println("Quem mora em Maricá? " + alunoPorRegiao.get("Maricá")); // get - Recupera um valor associado a uma chave
        System.out.println("Quem mora em Juiz de Fora? " + alunoPorRegiao.get("Juiz de Fora"));
        
        alunoPorRegiao.remove("Juiz de Fora"); // remove - Remove um valor associado a uma chave

        System.out.println("Quem mora em Juiz de Fora? " + alunoPorRegiao.getOrDefault("Juiz de Fora", "Não encontrado"));
        
        tamanho = alunoPorRegiao.size(); // size - Retorna a quantidade de elementos no Map
        System.out.println();
        System.out.println("Quantidade de elementos no Map (após remoção): " + tamanho);
        
        System.out.println();

        for(String regiao : alunoPorRegiao.keySet()) { // keySet - Retorna um Set com todas as chaves do Map
            System.out.println("REGIÃO: " + regiao);

        }

        System.out.println();

        for(String nome : alunoPorRegiao.values()) { // values - Retorna uma Collection com todos os valores do Map
            System.out.println("NOME: " + nome);
        }
        System.out.println();

        for(String regiao : alunoPorRegiao.keySet()) { // keySet - Retorna um Set com todas as chaves do Map
            System.out.println(regiao + " - " + alunoPorRegiao.get(regiao)); // get - Recupera um valor associado a uma chave

        }

        System.out.println();
        System.out.println("CIDADES X ALUNOS");
        for(Map.Entry<String, String> item : alunoPorRegiao.entrySet()) { // entrySet - Retorna um Set com todas as entradas do Map
            System.out.println(item.getKey() + " - " + item.getValue()); // getKey - Retorna a chave da entrada, getValue - Retorna o valor da entrada

        }
    }
}
