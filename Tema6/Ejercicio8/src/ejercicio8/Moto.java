/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio8;

/**
 *
 * @author ruskakimadze
 */
public class Moto extends Vehiculo{
    //atributos
    private boolean haciendoCaballito;
    
    //constructores

    public Moto() {
        super();
        this.haciendoCaballito = false;
    }
    
    public Moto(int velocidad, boolean haciendoCaballito) {
        super(velocidad);
        this.haciendoCaballito = haciendoCaballito;
    }
    
    //metodos
    //getters y setters
    public boolean isHaciendoCaballito() {    
        return haciendoCaballito;
    }

    public void setHaciendoCaballito(boolean haciendoCaballito) {
        this.haciendoCaballito = haciendoCaballito;
    }
    
    public void hacerCaballito(){
        if(this.haciendoCaballito){
            System.out.println("La moto está haciendo un caballito. La velocidad aumenta");
            super.setVelocidad(super.getVelocidad() + 15);
        }else{
            System.out.println("La moto está haciendo un caballito. La velocidad aumenta");
        }
    }
    
    //el metodo abstracto
    @Override
    public void mostrarMovimiento() {
        System.out.println("La moto está ciculando a " + super.getVelocidad() + " km/h");
    }
    
    //toString
    @Override
    public String toString() {
        return super.toString() + " y el haciendo caballito es: " + this.haciendoCaballito;
    }
    
   

    
}
