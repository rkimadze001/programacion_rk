/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio23;

/**
 *
 * @author ruskakimadze
 */
public class Taxi extends Vehiculo{
    //atributos
    private int numeroLicencia;
    //constructores
    public Taxi(){
        super();
        this.numeroLicencia = 0;
    }
    
    public Taxi(String matricula, String modelo, int potenciaCV, int numeroLicencia){
        super(matricula, modelo, potenciaCV);
        this.numeroLicencia = numeroLicencia;
    }
    //metodos
    //getters y setters
    public int getNumeroLicencia(){
        return this.numeroLicencia;
    }
    
    public void setNumeroLicencia(int numeroLicencia){
        this.numeroLicencia = numeroLicencia;
    }
    
    //toString
    @Override
    public String toString(){
        return super.toString() + "\nNumero De Licencia: " + this.numeroLicencia;
    }
}
