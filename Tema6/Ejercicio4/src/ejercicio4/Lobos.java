/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio4;

/**
 *
 * @author ruskakimadze
 */
public class Lobos extends Canidos{
    //constructor
    public Lobos() {    
        super();
    }
    public Lobos(String nombre, int edad, float peso) {    
        super(nombre, edad, peso);
    }
    //metodos abstractos
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido de lobo "+super.getNombre()+" es el aullido");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion de lobo "+super.getNombre()+" es la carnívora");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitant de lobo "+super.getNombre()+" es el bosque");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifico de lobo "+super.getNombre()+" es Canis lupus");
    }
 
    //toString

    @Override
    public String toString() {
        return super.toString();
    }
}
