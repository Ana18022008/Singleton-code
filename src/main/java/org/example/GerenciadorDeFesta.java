package org.example;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeFesta {
    // A variável instancia vai armazenar a única instância da classe
    private static GerenciadorDeFesta instancia;

    private String temaDaFesta;
    private List<String> listaDeConvidados;
    private List<String> playlistDeMusicas;
    private List<String> bebidasDisponiveis;

    // Construtor privado para evitar criação de instâncias fora da classe
    private GerenciadorDeFesta() {

        temaDaFesta = "Festa Black Tie";  // Tema inicial da festa
        listaDeConvidados = new ArrayList<>();
        playlistDeMusicas = new ArrayList<>();
        bebidasDisponiveis = new ArrayList<>();
        System.out.println("O Gerenciador de Festa foi criado! Pronto para organizar uma festa incrível!");
    }

    // Método que garante a existência de uma única instância
    public static GerenciadorDeFesta getInstancia() {
        // Se ainda não foi criada uma instância, cria uma nova
        if (instancia == null) {
            instancia = new GerenciadorDeFesta();
        }
        // Retorna a instância única criada ou reutilizada
        return instancia;
    }

    public void definirTema(String tema) {
        temaDaFesta = tema;
        System.out.println("O tema da festa foi alterado para: " + tema);
    }

    public void convidarConvidado(String convidado) {
        listaDeConvidados.add(convidado);
        System.out.println("O convidado " + convidado + " foi adicionado à lista de convidados!");
    }

    public void adicionarMusica(String musica) {
        playlistDeMusicas.add(musica);
        System.out.println("A música '" + musica + "' foi adicionada à playlist!");
    }

    public void adicionarBebida(String bebida) {
        bebidasDisponiveis.add(bebida);
        System.out.println("A bebida '" + bebida + "' foi adicionada ao cardápio!");
    }

    public void mostrarDetalhesDaFesta() {
        System.out.println("\nDetalhes da festa:");
        System.out.println("Tema da festa: " + temaDaFesta);
        System.out.println("Convidados: " + String.join(", ", listaDeConvidados));
        System.out.println("Playlist de músicas: " + String.join(", ", playlistDeMusicas));
        System.out.println("Bebidas disponíveis: " + String.join(", ", bebidasDisponiveis));
    }

}

