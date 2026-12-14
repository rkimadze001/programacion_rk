/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

/**
 * Programa: crea una clase llamada Persona que contenga un atributo nombre 
 * y el método abstracto saludar. Crea también las clases Profesor (hereda de 
 * Persona y tiene el atributo especialidad) y Alumno (hereda de Persona y tiene 
 * el atributo grupo).
 * @author Rusudan Kimadze
 */
public class test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       //crear objetos
       Profesor profesor1 = new Profesor("Nina", "analitica de datos");
       Alumno alumno1 = new Alumno("Nia", "DAW");
       
       //comprobar metodo Saludar()
       profesor1.saludar();
       alumno1.saludar();
       
       //utilizar polimorfismo para crear objetos y comprobamos si funciona el metodo saludar
       Persona persona;
       persona = new Profesor("Irakli", "Ingeneria");
       persona.saludar();
       
       persona = new Alumno("Lika", "SI");
       persona.saludar();     
       
    }
    
}
