/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio21;

/**
 *
 * @author ruskakimadze
 */
public class CuentaClave extends Cuenta{
    //atributos
    
    private int clave;
    
    //constructores
    
    public CuentaClave(){
        super();
        this.clave = 0;
    }
    
    public CuentaClave(float saldo, int clave){
        super(saldo);
        this.clave = clave;
    }
    //metodos
    //getters y setters
    public int getClave(){
        return this.clave;
    }
    
    public void setClave(int clave){
        this.clave = clave;
    }
    
    @Override
    public void extraer(float c){
        if(super.getSaldo()>=c){
            super.extraer(c);
        }
    }
    
    //toString
    @Override
    public String toString(){
        return "Tu saldo es: " + super.getSaldo();
    }
}
