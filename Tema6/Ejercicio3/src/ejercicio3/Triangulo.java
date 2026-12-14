/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

/**
 *
 * @author ruskakimadze
 */
public abstract class Triangulo extends FiguraGeometrica {
    //atributos
    private double base;
    private double altura;
    
    //constructores
    public Triangulo() {
        super();
        this.base = 0;
        this.altura = 0;
    } 
    
    public Triangulo(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }   
    
    

    //metodos
    //getters y setters
    
    public void setBase(double base) {
        this.base = base;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }
    
    
    //toString

    @Override
    public String toString() {
        return super.toString() + " y parametros son: base es: " + this.base + " y altura es: " + this.altura;
    }
    
    
    

    
}
