/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio34;

/**
 *
 * @author ruskakimadze
 */
public class Ejercicio34 {
    static int cont = 0;
    public static int invertirNumero(int numero){
        if(cont == 1){
            return numero;
        }else{
            cont ++;
            return numero%10*10 + invertirNumero(numero%10);
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(invertirNumero(125));
    }
    
}
