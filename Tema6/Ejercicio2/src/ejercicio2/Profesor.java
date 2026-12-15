/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio2;

/**
 *
 * @author ruskakimadze
 */
public class Profesor extends Persona{
    //atributos
    private String especialidad;
    //constructores
    public Profesor() {
        super();
        this.especialidad = "";
    }
    
    public Profesor(String nombre, String especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }
    
    //metodos
    //getters y setters
    
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public void saludar() {
        System.out.println("Hola, soy el profesor "+super.getNombre()+" y soy de la especialidad de "+this.especialidad+".");
    }
    //toString

    @Override
    public String toString() {
        return super.toString() + "y la especialidad es " + this.especialidad +".";
    }
    
}
