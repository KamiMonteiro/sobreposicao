/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animal;

/**
 *
 * @author Kami
 */
public abstract class Animal {
    //Atribustos
    protected double peso;
    protected int idade;
    protected int membros;
    
   // Construtor
    public Animal(double peso, int idade, int membros) {
        this.peso = peso;
        this.idade = idade;
        this.membros = membros;
    }
    
    // Métodos abstratos
    public abstract void locomover();
    public abstract void alimentar();
    public abstract void emitirSom();

   public double getPeso() {
    return peso;
}
   
   public int getIdade() {
    return idade;
}
   
   public int getMembros() {
    return membros;
}

}