/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio4;

/**
 *
 * @author ruskakimadze
 */
public class Leones extends Felinos{
    //constructor
    public Leones() {    
        super();
    }
    public Leones(String nombre, int edad, float peso) {    
        super(nombre, edad, peso);
    }
    //metodos abstractos
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido de leon "+super.getNombre()+" es el rugido");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion de leon "+super.getNombre()+" es la carnívora");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitant de leon "+super.getNombre()+" es la sabana");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifivo de leon "+super.getNombre()+" es Panthera leo");
    }
 
    //toString

    @Override
    public String toString() {
        return super.toString();
    }
}
