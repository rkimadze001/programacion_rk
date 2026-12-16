/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio7;

/**
 * Programa: crea una interfaz ControlRemoto con los siguientes métodos 
 * de tipo void: apagar(), encender(), bajarVolumen(), subirVolumen() y 
 * cambiarCanal(float canal), tambien crea dos clases Television y Radio.
 * @author ruskakimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //crear objeto de la clase Televisor
        System.out.println("----------Televisor---------");
        Televisor tele1 = new Televisor();
        System.out.println(tele1.toString());
        tele1.encender();
        System.out.println("El volumen actual es: " + tele1.getVolumen() );
        tele1.cambiarCanal(15);
        tele1.bajarVolumen();
        tele1.subirVolumen();
        tele1.apagar();
        
        //crear objeto de la clase Radio
         System.out.println("\n----------Radio---------");
        Radio radio1 = new Radio();
        System.out.println(radio1.toString());
        radio1.encender();
        System.out.println("El volumen actual es: " + radio1.getVolumen() );
        radio1.cambiarCanal(101.1f);
        radio1.bajarVolumen();
        radio1.subirVolumen();
        radio1.apagar();
    }
    
}
