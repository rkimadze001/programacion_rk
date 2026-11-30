/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio24;

/**
 *
 * @author ruskakimadze
 */
public class ProductoFresco extends Producto {
    //atributos
    private String fechaEnvasado;
    private String paisOrigen;
    
    //constructores
    public ProductoFresco(){
        super();
        this.fechaEnvasado = "";
        this.paisOrigen = "";
    }
    
    public ProductoFresco(String fechaCaducidad, int numeroLote, String fechaEnvasado, String pasiOrigen){
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = pasiOrigen;
    }
    
    
    //metodos
    //getters y setters
    public void setFechaEnvasado(String fechaEnvasado){
        this.fechaEnvasado = fechaEnvasado;
    }
    
    public void setPaisOrigen(String paisOrigen){
        this.paisOrigen = paisOrigen;
    }
    
    public String getFechaEnvasado(){
        return this.fechaEnvasado;
    }
    
    public String getPaisOrigen(){
        return this.paisOrigen;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nFecha de envasado: " + this.fechaEnvasado +
                "\nPais de origen: " + this.paisOrigen;
    }
}
