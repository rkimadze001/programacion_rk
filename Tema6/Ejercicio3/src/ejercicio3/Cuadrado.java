/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

/**
 *
 * @author ruskakimadze
 */
public class Cuadrado extends FiguraGeometrica {
    //atributos
    private double longitudLado;
    
    //constructores
    public Cuadrado() {
        super();
        this.longitudLado = 0;
    }
    
    public Cuadrado(double longitudLado, String color) {
        super(color);
        this.longitudLado = longitudLado;
    }
    
    //metodos
    //getters y setters
    public double getLongitudLado() {
        return longitudLado;
    }
    public void setLongitudLado(double longitudLado) {
        this.longitudLado = longitudLado;
    }

    //implementar los metodos abstractos
    @Override
    public void calcularArea() {
        System.out.println("El area de cuadrado "+ super.getColor()+" es: " + Math.pow(this.longitudLado,2));

    }

    @Override
    public void calcularPerimetro() {
        System.out.println("El perimetro de cuadrado "+ super.getColor()+" es: " + 4*this.longitudLado);
    }

    
    //toString
    @Override
    public String toString() {
        return super.toString() + "y la longitud de los lados son: " + this.longitudLado;
        
    }

    
}
