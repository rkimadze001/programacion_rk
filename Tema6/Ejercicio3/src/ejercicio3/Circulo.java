/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

/**
 *
 * @author ruskakimadze
 */
public class Circulo extends FiguraGeometrica{
    
    //atributos
    private double radio;
    
    //constructores
    public Circulo() {    
        super();
        this.radio = 0;
    }
    
    public Circulo(double radio, String color) {    
        super(color);
        this.radio = radio;
    }

    //metodos
    //getters y setters

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    
    //sobreescribir metodos abstractos 
    @Override
    public void calcularArea() {
        System.out.println("El area de circulo "+ super.getColor()+" es: " + Math.PI * Math.pow(radio, 2));
    }

    @Override
    public void calcularPerimetro() {
       System.out.println("El perimetro de circulo "+ super.getColor()+" es: " + 2*Math.PI*radio);

    }
    
    //toString

    @Override
    public String toString() {
        return super.toString() + "y el radio es " + this.radio;
    }
    
    
    
}
