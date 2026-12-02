/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author alumno
 */
public class Examen {
    //atributos
    private String nombreAsignatura;
    private int aula;
    private Fecha fecha;
    private Hora hora;
    
    //constructores
    public Examen(){
        this.nombreAsignatura = "";
        this.aula = 0;
        this.fecha = new Fecha();
        this.hora = new Hora();
    }
    
    public Examen(String nombreAsignatura, int aula, Fecha fecha, Hora hora){
        this.nombreAsignatura = nombreAsignatura;
        this.aula = aula;
        this.fecha = fecha;
        this.hora = hora;
    }
    
    //metodos
    //setters y getters
    
    public void setNombreAsignatura(String nombreAsignatura){
        this.nombreAsignatura = nombreAsignatura;
    }
    
    public void setAula(int aula){
        this.aula = aula;
    }
    
    public void setFecha(Fecha fecha){
        this.fecha = fecha;
    }
    
    public void setHora(Hora hora){
        this.hora = hora;
    }
    
    public String getNombreAsignatura(){
        return this.nombreAsignatura;
    }
    
    public int getAula(){
        return this.aula;
    }
    
    public Fecha getFecha(){
        return this.fecha;
    }
    
    public Hora getHora(){
        return this.hora;
    }
   
    
    //toString
    @Override
    public String toString(){
        return "Nombre de la asignatura: " + this.nombreAsignatura +
                "\nAula: " + this.aula +
                "\nFecha: " + this.fecha.mostrarConFormato() +
                "\nHora: " + this.hora.mostrarConFormato();
    }
    
}
