/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio23;

/**
 *
 * @author ruskakimadze
 */
public class Autobus extends Vehiculo{
    //atributos
    private int numeroPlazas;
    
    //constructores
    public Autobus(){
       super();
       this.numeroPlazas = 0;
    }
    
    public Autobus(String matricula, String modelo, int potenciaCV, int numeroPlazas){
        super(matricula, modelo, potenciaCV);
        this.numeroPlazas = numeroPlazas;
    }
    //metodos
    
    //getters y setters
    public void setNumeroPlazas(int numeroPlazas){
        this.numeroPlazas = numeroPlazas;
    }
    
    public int getNumeroPlazas(){
        return this.numeroPlazas;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nNumero De Plazas: " + this.numeroPlazas;
    }
}
