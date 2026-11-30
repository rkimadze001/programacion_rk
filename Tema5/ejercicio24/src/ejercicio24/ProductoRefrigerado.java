/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio24;

/**
 *
 * @author ruskakimadze
 */
public class ProductoRefrigerado extends Producto {
    //atributos
    private int codigoSupervision;
    
    //constructores
    public ProductoRefrigerado(){
        super();
        this.codigoSupervision = 0;
    }
    
    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, int codigoSupervision){
        super(fechaCaducidad, numeroLote);
        this.codigoSupervision = codigoSupervision;
    }
    
    
    //metodos
    //getters y setters
    public int getCodigoSupervision(){
        return this.codigoSupervision;
    }
    
    public void setCodigoSupervision(int codigoSupervision){
        this.codigoSupervision = codigoSupervision;
    }
    
   
    //toString
    
    @Override
    public String toString(){
        return super.toString() + "\nCodigo del supervision: " + this.codigoSupervision;
    }
}
