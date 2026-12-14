/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ruskakimadze
 */
public class Rectangulo extends FiguraGeometrica{
    //atributos
    private double base;
    private double altura;
    
    //constructores
    public Rectangulo() {
        super();
        this.base = 0;
        this.altura = 0;
    }
    
    public Rectangulo(double base, double altura, String color) {
            super(color);
            this.base = base;
            this.altura = altura;
    }
    
    //metodos
    //getters y setters

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    
    //sobreescribir metodos abstractos
     @Override
    public void calcularArea() {
         System.out.println("El are da rectangulo " + super.getColor()+ " es: "  + this.base*this.altura);
    }

    @Override
    public void calcularPerimetro() {
         System.out.println("El perimetro da rectangulo " + super.getColor()+ " es: "  + 2*(this.base+this.altura));
    }

    //toString
    @Override
    public String toString() {
        return super.toString() + "y el base es: " + this.base + "\n"
                + "La altura es: " + this.altura;
        
    }
   
    
}