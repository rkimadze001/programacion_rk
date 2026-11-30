/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio22;

/**
 *
 * @author ruskakimadze
 */
public class Mascota {
    //atributos
    private String nombre;
    private float precio;
    private int stock;
    
    
    //constructores
    public Mascota(){
        this.nombre = "";
        this.precio = 0.0f;
        this.stock = 0;
    }
    
    public Mascota(String nombre, float precio, int stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
    //metodos
    //getters y setters
    public String getNombre(){
        return this.nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public float getPrecio(){
        return this.precio;
    }
    
    public void setPrecio(float precio){
        this.precio = precio;
    }
    
    public int getStock(){
        return this.stock;
    }
    
    public void setStock(int stock){
        this.stock = stock;
    }

    
    public void reducirStock(int s){
        this.stock -= s;
    }
    
    public float calcularPrecio(int cantidad){
        return cantidad*this.precio;
    }
  
    //toString 
    @Override
    public String toString(){
        return "Nombre: " + this.nombre +
                "\nPrecio: " + this.precio +
                "\nStrock: " + this.stock;
                    
    }
}
