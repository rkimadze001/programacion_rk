/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio4;

/**
 *
 * @author ruskakimadze
 */
public abstract class Animal {
    //atributos
    private String nombre;
    private int edad;
    private float peso;
    
    //constructores
    public Animal() {
        this.nombre = "";
        this.edad = 0;
        this.peso = 0.0f;
    }
    
    public Animal(String nombre, int edad, float peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }
    
    

    //metodos
    //getters y setters
    public void setPeso(float peso) {
        this.peso = peso;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public float getPeso() {
        return peso;
    }
    
    //metodos abstractos
    public abstract void mostrarSonido();
    
    public abstract void mostrarAlimentacion();
    
    public abstract void mostrarHabitat();
    
    public abstract void mostrarNombreCientifico();
    
    //toString

    @Override
    public String toString() {
        return "El nombre es " + this.nombre + "\nla edad es " + this.edad + "\n el peso es " + this.peso;
    }
    

    
}
