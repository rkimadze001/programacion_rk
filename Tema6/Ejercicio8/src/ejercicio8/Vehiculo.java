/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio8;

/**
 *
 * @author ruskakimadze
 */
public abstract class Vehiculo {
    //atributos
    private int velocidad;
    
    //constructores
    public Vehiculo() {    
        this.velocidad = 0;
    }
    
    public Vehiculo(int velocidad) {    
        this.velocidad = velocidad;
    }

    //metodos
    //getters y setters
    public int getVelocidad() {    
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    //el metodo abstracto
    public abstract void mostrarMovimiento();
    
    //toString

    @Override
    public String toString() {
        return "El velocidad es: " + this.velocidad;
    }
    
}
