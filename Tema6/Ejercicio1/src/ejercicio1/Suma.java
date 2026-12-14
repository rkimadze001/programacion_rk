/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio1;

/**
 * Programa: 
 * @author Rusudan Kimadze
 */
public class Suma extends Calculadora {
     //atributos
    private int sumando;
    //constructores

    public Suma() {
        super();
        this.sumando = 0;
    }

    public Suma(int sumando, int numero) {
        super(numero);
        this.sumando = sumando;
    }
    
    //metodos
    
    //getters y setters

    public int getSumando() {
        return sumando;
    }

    public void setSumando(int sumando) {
        this.sumando = sumando;
    }

    @Override
    public void realizarOperacion() {
        int resultado = getNumero() + this.sumando;
        System.out.println("La suma de " + super.getNumero() + " y "+this.sumando + " es: " + 
               resultado );
    }
    
    //toString

    @Override
    public String toString() {
        return  super.toString() + " y el sumando es " + sumando;
    }
}
