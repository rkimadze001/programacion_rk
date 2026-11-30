/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio24;

/**
 *
 * @author ruskakimadze
 */
public class Producto {
    //atributos
    private String fechaCaducidad;
    private int numeroLote;
    
    //constructores
    public Producto(){
        this.fechaCaducidad = "";
        this.numeroLote= 0;
    }
    
    public Producto(String fechaCaducidad, int numeroLote){
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote= numeroLote;
    }
    
    
    //metodos
    //getters y setters
    public void setFechaCaducidad (String fechaCaducidad){
        this.fechaCaducidad = fechaCaducidad;
    }
    
    public String getFechaCaducidad (){
        return this.fechaCaducidad;
    }
    
    public void setNumeroLote(int numeroLote){
        this.numeroLote = numeroLote;
    }
    
    public int getNumeroLote (){
       return this.numeroLote;
    }

    //toString
    
    @Override
    public String toString(){
        return "Fecha de Caducidad: " + this.fechaCaducidad +
                "\nNumero de lote: " + this.numeroLote;
    }
}
