/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica;

/**
 *
 * @author ruskakimadze
 */
public class Practica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //no podemos cear objeto de clase abstracte
//        Calculadora calculadora = new Calculadora();

        Suma suma = new Suma(3,6);
        suma.realizarOperacion();
        
        Multiplicacion multiplicacion = new Multiplicacion(3,6);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia();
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
