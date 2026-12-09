/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package practica;

/**
 *
 * @author ruskakimadze
 */
public class Multiplicacion extends Calculadora{
    //atributos
    private int multiplicador;
    //constructores
    public Multiplicacion() {
        super();
        this.multiplicador = 0;
    }

    public Multiplicacion(int multiplicador, int numero) {
        super(numero);
        this.multiplicador = multiplicador;
    }
    
    
    //metodos
    //getters y setters
     public int getMultiplicador() {
        return multiplicador;
    }
     
    public void setMultiplicador(int multiplicador) {
        this.multiplicador = multiplicador;
    }

     @Override
    public void realizarOperacion() {
         System.out.println("La multiplicacion de " + super.getNumero() + " y "+this.multiplicador + " es: " + 
                getNumero() * this.multiplicador);
    }
    
    
    //toString

    @Override
    public String toString() {
        return super.toString() + " y el multiplicador es  " + this.multiplicador;
    }
    
   

    
   
    
}
