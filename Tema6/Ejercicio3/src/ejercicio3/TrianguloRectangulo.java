/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio3;

/**
 *
 * @author ruskakimadze
 */
public class TrianguloRectangulo extends Triangulo {
    
    //constructores
    public TrianguloRectangulo() {
        super();
    }

    public TrianguloRectangulo(double base, double altura, String color) {
        super(base, altura, color);
    }
    
    
    //metodos
    public double calcularHipotenusa(){
        return Math.sqrt(Math.pow(super.getBase(), 2) + Math.pow(super.getAltura(), 2));
    }
    
    public void comprobarTipoDeRectangulo(){
        double hipotenusa = this.calcularHipotenusa();
        double base2= Math.sqrt(Math.pow(hipotenusa, 2) - Math.pow(super.getBase(), 2));
       
        if (hipotenusa == base2 && hipotenusa == super.getBase()){
            System.out.println("El triangulo es Equilátero");
        }else if(base2 == super.getBase() && base2 != hipotenusa){
            System.out.println("El triangulo es Isósceles");
        }else{
            System.out.println("El triangulo es escaleno");
        }
    }

    //implementar los metodos abstractos

    @Override
    public void calcularArea() {
       System.out.println("El are da triangulo rectangulo "+super.getColor()+" es: " + (super.getAltura()*super.getBase())/2);

    }

    @Override
    public void calcularPerimetro() {
        double base1 =  super.getBase();  
        double hipotenusa =  this.calcularHipotenusa();
        double base2 = Math.sqrt(Math.pow(hipotenusa, 2) - Math.pow(base1, 2));
        double perimetro = base2 +base1 + hipotenusa;
        
        System.out.println("El perimetro da triangulo rectangulo " + super.getColor()+ " es: "  + perimetro );  
    }
    
    //toString

    @Override
    public String toString() {
        return super.toString();
    }
    
    
}
