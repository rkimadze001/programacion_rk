/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio24;

/**
 *
 * @author ruskakimadze
 */
public class ProductoCongelado extends Producto{
    //atributos
    private int temperaturaRecomendada;
    
    //constructores
    public ProductoCongelado(){
        super();
        this.temperaturaRecomendada = 0;
    }
    
    public ProductoCongelado(String fechaCaducidad, int numeroLote, int temperaturaRecomendada){
        super(fechaCaducidad, numeroLote);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    //metodos
    //getters y setters
    public void setTemperaturaRecomendada(int temperaturaRecomendada){
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    public int getTemperaturaRecomendada(){
        return this.temperaturaRecomendada;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nTemperatura de congelacion: " + this.temperaturaRecomendada;
    }
}
