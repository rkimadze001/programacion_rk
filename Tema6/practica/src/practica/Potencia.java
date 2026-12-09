/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package practica;

/**
 *
 * @author ruskakimadze
 */
public class Potencia extends Calculadora{
    //atributos
    private int exponente;
    
    //constructores
    
    public Potencia() {
        super();
        this.exponente = 0;
    }
    
    public Potencia(int exponente, int numero) {
        super(numero);
        this.exponente = exponente;
    }
    
    
    //metodos
    //getters y setters
    public int getExponente() {
        return exponente;
    }
    
    public void setExponente(int exponente) {
        this.exponente = exponente;
    }

    @Override
    public void realizarOperacion() {
       
        System.out.println("La potencia de " + super.getNumero() + " elevado a " + this.exponente
        + " es: " + Math.pow(getNumero(), exponente)) ;
    }
    
    
    //toString

    @Override
    public String toString() {
        return super.toString() + " y el exponente es " + this.exponente;
    }
    
    
    
}
