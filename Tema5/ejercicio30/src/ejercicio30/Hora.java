/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author alumno
 */
public class Hora {
    //atributos
    private int hora;
    private int minuto;
    
    //constructores
    public Hora(){
        this.hora = 0;
        this.minuto = 0;
    }
    
    public Hora(int hora, int minuto){
        this.hora = hora;
        this.minuto = minuto;
    }
    
    //metodos
    //setters y getters
    public void setHora(int hora){
        this.hora = hora;
    }
    
    public void setMinuto(int minuto){
        this.minuto = minuto;
    }
    
    public int getHora(){
        return this.hora;
    }
    
    public int getMinuto(){
        return this.minuto;
    }
    
    //metodo mostrarConFormato con formato hh:mm
    public String mostrarConFormato(){
        return this.hora + ":" + this.minuto;
    }
    
    @Override
    public String toString(){
        return "Hora: " + this.hora +
                "\nMinuto: " + this.minuto;
    }
}
