/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio2;

/**
 *
 * @author ruskakimadze
 */
public abstract class Persona {
    //atributos
    private String nombre;
    
    //constructores
    public Persona() {
        this.nombre = "";
    }
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    //metodos
    //getters y setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    //el metodo abstract
    public abstract void saludar();
    //toString

    @Override
    public String toString() {
        return "El nombre de la persona es:  "+ this.nombre + ".";
    }
   
    
}
