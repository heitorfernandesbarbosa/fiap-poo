package br.com.fiapride.main;

// Importamos a classe Passageiro para que o sistema a reconheça
import br.com.fiapride.model.ChavePhillips;

public class SistemaPrincipal {

    public static void main(String[] args) {
    	ChavePhillips minhaChavePhillips = new ChavePhillips();
    	minhaChavePhillips.endentacao = "3 dentes";
    	minhaChavePhillips.largura = "15cm";
    	// Fabriquei a segunda (Instância 2)
    	ChavePhillips ChavePhillipsdoProfessor = new ChavePhillips();
    	ChavePhillipsdoProfessor.endentacao = "4 dentes";
    	ChavePhillipsdoProfessor.largura = "18cm";
    	System.out.println("Minha ChavePhillips é: " + minhaChavePhillips.endentacao);
    	System.out.println("A do professor é: " + ChavePhillipsdoProfessor.largura);
    }
}