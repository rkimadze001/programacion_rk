/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio31;

/**
 * Programa: tiene un método recursivo en JAVA que
 * escriba “Hola” 5 veces por pantalla.
 * @author RusudanKimadze
 */
public class Ejercicio31{
    
    /**
     * El metodo recursivo para imprimir mensage "Hola" cuantas vecez que pasamos como parametro
     * @param cantidad
     * @return 
     */
    public static String imprimirHola(int cantidad){
       if(cantidad == 1){
           return "Hola";
       }else{
           return "Hola\n" + imprimirHola(cantidad -1);
       }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //llamamos y imprimimos resultado de metodo recusivo
        System.out.println(imprimirHola(5));
    }
    
}
