/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 * Programa: crea una clase llamada Calculadora que contenga un atributo 
 * numero y el método abstracto realizarOperacion.
 * @author ruskakimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //crear objetos de cada subclase
        
        Suma suma = new Suma(3,6);
        suma.realizarOperacion();
        
        Multiplicacion multiplicacion = new Multiplicacion(3,6);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia(2,3);
        potencia.realizarOperacion();
        
        //polimorfismo
        Calculadora calculadora;
        calculadora = new Suma(2,2);
        calculadora.realizarOperacion();
        
        calculadora = new Multiplicacion(3,2);
        calculadora.realizarOperacion();
        
        calculadora = new Potencia(3,2);
        calculadora.realizarOperacion();
    }
    
}
