/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio6;

/**
 * programa: crees una interfaz Transformable que contenga operaciones con cadenas y luego crea
 * dos clases Libro y Persona.
 * @author ruskakimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear objetos de cada clase
        Libro libro1 = new Libro("Murder on the Orient Express", "Agatha Christie", "Mystery");
        Persona persona1 = new Persona("Agatha", "Mary Christie", "Aga");

        System.out.println("---------- Libro 1 ----------");
        System.out.println(libro1.toString());
        System.out.println("Todo concatenado: " + libro1.concatenarTodo());
        System.out.println("Iniciales: " + libro1.obtenerIniciales());
        libro1.contarVocales();
        System.out.println("Cadena mas larga: " + libro1.obtenerCadenaMasLarga());
        System.out.println("Buscar Mystery: " + libro1.buscarCadena("Mystery"));
        System.out.println("Buscar Romance: " + libro1.buscarCadena("Romance"));


        System.out.println("\n---------- Persona 1 ----------");
        System.out.println(persona1.toString());
        System.out.println("Todo concatenado: " + persona1.concatenarTodo());
        System.out.println("Iniciales: " + persona1.obtenerIniciales());
        persona1.contarVocales();
        System.out.println("Cadena mas larga: " + persona1.obtenerCadenaMasLarga());
        System.out.println("Buscar Aga: " + persona1.buscarCadena("Aga"));
        System.out.println("Buscar Poirot: " + persona1.buscarCadena("Poirot"));

        //polimorfismo de interfaces
        Transformable transformable1;
        System.out.println("\n---------- Libro 2 ----------");
        transformable1 = new Libro("A Study in Scarlet", "Doyle", "Detective");
        System.out.println(transformable1.toString());
        System.out.println("Todo concatenado: " + transformable1.concatenarTodo());
        System.out.println("Iniciales: " + transformable1.obtenerIniciales());
        transformable1.contarVocales();
        System.out.println("Cadena mas larga: " + transformable1.obtenerCadenaMasLarga());
        System.out.println("Buscar Detective: " + transformable1.buscarCadena("Detective"));
        System.out.println("Buscar Mystery: " + transformable1.buscarCadena("Mystery"));

        Transformable transformable2;
        System.out.println("\n---------- Persona 2 ----------");
        transformable2 = new Persona("Sherlock", "Holmes", "Sher");
        System.out.println(transformable2.toString());
        System.out.println("Todo concatenado: " + transformable2.concatenarTodo());
        System.out.println("Iniciales: " + transformable2.obtenerIniciales());
        transformable2.contarVocales();
        System.out.println("Cadena mas larga: " + transformable2.obtenerCadenaMasLarga());
        System.out.println("Buscar Sher: " + transformable2.buscarCadena("Sher"));
        System.out.println("Buscar Watson: " + transformable2.buscarCadena("Watson"));
        
    }
    
}
