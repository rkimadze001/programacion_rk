/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author alumno
 */
public class Fecha {
    //atributos
    private int dia;
    private int mes;
    private int anio;
    
    
    //constructores
    public Fecha(){
        this.dia = 0;
        this.mes = 0;
        this.anio = 0;
    }
    
    public Fecha(int dia, int mes, int anio){
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    
    //metodos
    //setters y getters
    public void setDia(int dia){
        this.dia = dia;
    }
    public void setMes(int mes){
        this.mes = mes;
    }
    public void setAnio(int anio){
        this.anio = anio;
    }
    
    public int getDia(){
        return this.dia;
    }
    
    public int getMes(){
        return this.mes;
    }
    
    public int getAnio(){
        return this.anio;
    }
    
    
    
    //metodo mostrarConFormato con formato dd/mm/aaaa.  
    
    public void mostrarConFormato(){
        System.out.println(this.dia+"/" + this.mes + "/" + this.anio);
    }
            
    @Override
    public String toString(){
        return "Dia: " + this.dia+
                "\nMes: " + this.mes+
                "\nAnio: " + this.anio;
    }
}
