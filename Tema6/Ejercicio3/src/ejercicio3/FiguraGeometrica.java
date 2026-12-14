/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

/**
 *
 * @author ruskakimadze
 */
public abstract class FiguraGeometrica {
    //atributos
    private String color;
    
    //constructores
    
    public FiguraGeometrica() {
        this.color = "";
    }
    public FiguraGeometrica(String color) {
        this.color = color;
    }
    //metodos
    //getters y setters

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    //metodos abstractos
    public abstract void calcularArea();
    
    public abstract void calcularPerimetro();
    
    //toString

    @Override
    public String toString() {
        return "El color es " + this.color;
    }

    
}
