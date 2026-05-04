/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal;

/**
 *
 * @author Kami
 */

public class Main {
    public static void main(String[] args) {

        Animal mamifero01 = new Mamifero(26.5, 2, 4, "Marrom");
        Animal reptil02 = new Reptil(8.5, 6, 0, "Verde");
        Animal cachorro03 = new Cachorro(5.5, 1, 4, "Caramelo");

        System.out.println("=== Mamifero ===");
        System.out.println("Peso: " + mamifero01.getPeso());
        System.out.println("Idade: " + mamifero01.getIdade());
        System.out.println("Membros: " + mamifero01.getMembros());
        mamifero01.locomover();
        mamifero01.alimentar();
        mamifero01.emitirSom();

        System.out.println("\n=== Reptil ===");
        System.out.println("Peso: " + reptil02.getPeso());
        System.out.println("Idade: " + reptil02.getIdade());
        System.out.println("Membros: " + reptil02.getMembros());
        reptil02.locomover();
        reptil02.alimentar();
        reptil02.emitirSom();
        
        //cahorro quee está herdando os metodos de maifero
        System.out.println("\n=== Cachorro ===");
        System.out.println("Peso: " + cachorro03.getPeso());
        System.out.println("Idade: " + cachorro03.getIdade());
        System.out.println("Membros: " + cachorro03.getMembros());
        cachorro03.locomover();
        cachorro03.alimentar();
        cachorro03.emitirSom();
    }
}


