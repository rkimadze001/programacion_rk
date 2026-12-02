/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio33;

/**
 *
 * @author ruskakimadze
 */
public class Ejercicio33 {
    
    /**
     * El metodo recursivo que suma los N primeros enteros y devolva este valor
     * @param numero
     * @return 
     */
    public static int sumarEnteros(int numero){
        if(numero == 1){
           return numero;
        }else{
            return numero + sumarEnteros(numero-1);
        }
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(sumarEnteros(5));;
    }
    
}
