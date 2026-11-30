/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio23;

/**
 *
 * @author ruskakimadze
 */
public class Vehiculo {
    //atributos
    private String matricula;
    private String modelo;
    private int potenciaCV;
    
    //constructores
    public Vehiculo(){
        this.matricula = "";
        this.modelo = "";
        this.potenciaCV =0;
    }
    
    public Vehiculo(String matricula, String modelo, int potenciaCV){
        this.matricula = matricula;
        this.modelo = modelo;
        this.potenciaCV =potenciaCV;
    }
    //metodos
    //getters y setters
    public String getMatricula(){
        return this.matricula;
    }
    
    public String getModelo(){
        return this.modelo;
    }
    
    public int getPotenciaCV(){
        return this.potenciaCV;
    }
    
    public void setMatricula(String matricula){
       this.matricula = matricula;
    }
    
    public void setModelo(String modelo){
       this.modelo = modelo;
    }
    
    public void setPotenciaCV(int potencia){
       this.potenciaCV = potencia;
    }
    
    //toString
    @Override
    public String toString(){
        return "Matricula: " + this.matricula +
                "\nModelo: " + this.modelo +
                "\nPotenciaCV: " + this.potenciaCV;
    }
}
