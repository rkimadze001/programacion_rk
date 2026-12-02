/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio32;

/**
 *
 * @author ruskakimadze
 */
public class Ejercicio32 {
    
    /**
     * El metodo recursivo que suma dos valores de devolva resultado
     * @param numero1
     * @param numero2
     * @return 
     */
    public static int suma(int numero1, int numero2){
       if(numero2 == 0){
           return numero1;
       }else{
           return 1 + suma(numero1, numero2 - 1);
       }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(suma(3,4));
    }
    
}
