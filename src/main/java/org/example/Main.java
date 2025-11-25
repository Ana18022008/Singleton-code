package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GerenciadorDeFesta festa1 = GerenciadorDeFesta.getInstancia(); //instancia 1

        GerenciadorDeFesta festa2 = GerenciadorDeFesta.getInstancia(); //instancia 2 (deverá ser a mesma que a 1)

        festa1.definirTema("Festa Havaiana");

        festa1.convidarConvidado("John");
        festa1.convidarConvidado("Alice");
                                                            //fazendo modificações utilizando a instancia 1
        festa1.adicionarMusica("Despacito");
        festa1.adicionarMusica("Shape of You");

        festa1.adicionarBebida("Cerveja");
        festa1.adicionarBebida("Caipirinha");

        festa2.mostrarDetalhesDaFesta();                   // Mostrando as modificações pela instancia 2

        System.out.println("\nSerá que festa1 e festa2 são a mesma festa? " + (festa1 == festa2));
    }
}