package br.edu.infnet.app;

import java.io.FileWriter;
import java.io.IOException;

public class HistoricoArquivo {
    public static void registrar(String mensagem) {
        
        try (FileWriter escrita = new FileWriter("historico.txt", true)){
            
            escrita.write(mensagem + "\n");
            
            // escrita.close();
        } catch (IOException e) {
            
            System.out.println("[ERRO] Não foi possível registrar o histórico: " + e.getMessage());
        }
    }
}
