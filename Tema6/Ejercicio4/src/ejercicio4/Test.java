/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4;

/**
 * Programa: 
 * @author ruskakimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //crear objetod de cada clase
        Perros perro1 = new Perros("Loki", 2, 3.6f);
        Lobos lobo1 = new Lobos("Wolfy", 3, 3.6f);
        Leones leon1 = new Leones("Leo", 4,10.15f);
        Gatos gato1 = new Gatos("Mula", 1, 2.5f);
        
        
        System.out.println("============ Perro 1 ============");
        System.out.println(perro1.toString());
        perro1.mostrarSonido();
        perro1.mostrarAlimentacion();
        perro1.mostrarHabitat();
        perro1.mostrarNombreCientifico();
        
        
        System.out.println("\n============ Lobo 1 ============");
        System.out.println(lobo1.toString());
        lobo1.mostrarSonido();
        lobo1.mostrarAlimentacion();
        lobo1.mostrarHabitat();
        lobo1.mostrarNombreCientifico();
        
        System.out.println("\n============ Leon 1 ============");
        System.out.println(leon1.toString());
        leon1.mostrarSonido();
        leon1.mostrarAlimentacion();
        leon1.mostrarHabitat();
        leon1.mostrarNombreCientifico();
        
        System.out.println("\n============ Gato 1 ============");
        System.out.println(gato1.toString());
        gato1.mostrarSonido();
        gato1.mostrarAlimentacion();
        gato1.mostrarHabitat();
        gato1.mostrarNombreCientifico();
        
        //polimorfismo
        Animal animal;
        
        System.out.println("\n============ Perro 2 ============");

        animal = new Perros("Perri", 2, 3.6f);
        System.out.println(animal.toString());
        animal.mostrarSonido();
        animal.mostrarAlimentacion();
        animal.mostrarHabitat();
        animal.mostrarNombreCientifico();
        
        
        System.out.println("\n============ Lobo 2 ============");
        animal = new Lobos("Wiki", 3, 3.6f);
        System.out.println(animal.toString());
        animal.mostrarSonido();
        animal.mostrarAlimentacion();
        animal.mostrarHabitat();
        animal.mostrarNombreCientifico();
        
        System.out.println("\n============ Leon 2 ============");
        animal = new Leones("Luka", 3, 3.6f);
        System.out.println(animal.toString());
        animal.mostrarSonido();
        animal.mostrarAlimentacion();
        animal.mostrarHabitat();
        animal.mostrarNombreCientifico();
        
        System.out.println("\n============ Gato 2 ============");
        animal = new Gatos("Fifkia", 3, 3.6f);
        System.out.println(animal.toString());
        animal.mostrarSonido();
        animal.mostrarAlimentacion();
        animal.mostrarHabitat();
        animal.mostrarNombreCientifico();
    }
    
    
}
