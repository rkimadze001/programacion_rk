/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio1;

/**
 *
 * @author ruskakimadze
 */
public abstract class Calculadora {
    //atributos
    private int numero;
    //constructores
    public Calculadora(){
        this.numero = 0;
    }
    
    public Calculadora(int numero){
        this.numero = numero;
    }
    //metodos
    //getters y setters
    
    public int getNumero(){
        return this.numero;
    }
    
    public void setNumero(int numero){
        this.numero = numero;
    }
    
    public abstract void realizarOperacion();
    
    //toString
    @Override
    public String toString(){
        return "El numero es: " + this.numero;
    }
}
