/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal;

/**
 *
 * @author Kami
 */

public class Cachorro extends Mamifero {

    public Cachorro(double peso, int idade, int membros, String corPelo) {
        super(peso, idade, membros, corPelo);
    }

    @Override
    public void alimentar() {
        System.out.println("Racao");
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au au");
    }
}