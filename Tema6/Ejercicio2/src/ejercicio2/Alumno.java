/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio2;

/**
 *
 * @author ruskakimadze
 */
public class Alumno extends Persona{
    //atributos
    private String grupo;
    //constructores
    public Alumno() {
        super();
        this.grupo = "";
    }
    
    public Alumno(String nombre, String grupo) {
        super(nombre);
        this.grupo = grupo;
    }
    
    //metodos
    //getters y setters

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
    public String getGrupo() {
        return grupo;
    }
    
    @Override
    public void saludar(){
        System.out.println("Hola, soy el alumno "+super.getNombre()+" y estoy en el grupo de "+this.grupo+".");
    }
    //toString

    @Override
    public String toString() {
        return super.toString() + " y el grupo es" + this.grupo + ".";
    }
    

    
}
