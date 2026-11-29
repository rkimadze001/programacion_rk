/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio20;

/**
 *
 * @author ruskakimadze
 */
public class Cuenta {
    //atributos
    private float saldo;
    
    public static int candidadDeCuenta;
    
    //constructores
    public Cuenta(){
        this.saldo = 0.0f;
        contarCuenta();
    }
    
    public Cuenta(float saldo){
        this.saldo = saldo;
        contarCuenta();
    }
    
    //getters y setters
    public float getSaldo(){
        return this.saldo;
    }
    
    public void setSaldo(float saldo){
        this.saldo = saldo;
    }
    
    //metodos
    public void ingresar(float c){
        
       this.saldo += c; 
        
    }
    
    public void extraer(float c){
        this.saldo -= c;
    }
    
    //metodos estaticos
    public static void contarCuenta(){
        candidadDeCuenta ++;  
    }
    
    public static int mostrarCantidadDeCuenta(){
        return candidadDeCuenta;
    }
    
    
    //toString
    @Override
    public String toString(){
        return "Saldo: " + this.saldo;
    }
}
