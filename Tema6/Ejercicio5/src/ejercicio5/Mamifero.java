/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio5;

/**
 *
 * @author ruskakimadze
 */
public class Mamifero {
    //atributos
    private String nombre;
    private String sexo;
    private String color;
    private int edad;
    
    //constructores
    public Mamifero() {
        this.nombre = "";
        this.sexo = "";
        this.color = "";
        this.edad = 0;
    }
    public Mamifero(String nombre, String sexo, String color, int edad) {
        this.nombre = nombre;
        this.sexo = sexo;
        this.color = color;
        this.edad = edad;
    }
    //metodos
    //getters y setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public String getNombre() {
        return nombre;
    }

    public String getSexo() {
        return sexo;
    }

    public String getColor() {
        return color;
    }

    public int getEdad() {
        return edad;
    }
    
    //toString

    @Override
    public String toString() {
        return "El nombre es " + this.nombre + 
                "\nEl sexo es " + this.sexo + 
                "\nEl color es " + this.color + 
                "\nLa edad es " + this.edad;
    }

    

    
}
