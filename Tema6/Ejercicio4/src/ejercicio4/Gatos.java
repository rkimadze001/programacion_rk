/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio4;

/**
 *
 * @author ruskakimadze
 */
public class Gatos extends Felinos{
    //constructor
    public Gatos() {    
        super();
    }
    public Gatos(String nombre, int edad, float peso) {    
        super(nombre, edad, peso);
    }
    //metodos abstractos
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido de gato "+super.getNombre()+" es el maullido");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion de gato "+super.getNombre()+" es la ratones");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitant de gato "+super.getNombre()+" es domestico");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifico de gato "+super.getNombre()+" es Felis silvestris catus.");
    }
 
    //toString

    @Override
    public String toString() {
        return super.toString();
    }
}
