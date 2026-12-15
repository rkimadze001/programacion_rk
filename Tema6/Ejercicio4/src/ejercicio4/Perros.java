/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio4;

/**
 *
 * @author ruskakimadze
 */
public class Perros extends Canidos{
    //constructor
    public Perros() {    
        super();
    }
    public Perros(String nombre, int edad, float peso) {    
        super(nombre, edad, peso);
    }
    //metodos abstractos
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido de perro "+super.getNombre()+" es el ladrido");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion de perro "+super.getNombre()+" es la carnívora");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitant de perro "+super.getNombre()+" es domestico");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifico de perro "+super.getNombre()+" es Canis lupus familiaris");
    }
 
    //toString

    @Override
    public String toString() {
        return super.toString();
    }
    
}
