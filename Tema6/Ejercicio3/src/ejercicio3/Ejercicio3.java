/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

/**
 * Programa: modele varias figuras geométricas: el círculo, el rectángulo, el 
 * cuadrado y el triángulo rectángulo. Para ello, implementa una clase 
 * FiguraGeometrica que contenga un atributo color y dos métodos abstractos que 
 * permitan calcular el área y el perímetro de la figura.
 * @author Rusudan Kimadze
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // crear cada objeto
        
        Circulo circulo1 = new Circulo( 4, "rojo");
        Cuadrado cuadrado1 = new Cuadrado(10, "verde");
        Rectangulo rectangulo1 = new Rectangulo(10, 20, "amarillo");
        TrianguloRectangulo triangulo1 = new TrianguloRectangulo(20, 10, "rosa");
        
        //comprobar metodo calcularArea y calcularPerimetro
        System.out.println("============= Ciculo 1 ===============");
        circulo1.calcularArea();
        circulo1.calcularPerimetro();
        
        System.out.println("\n============= Cuadrado 1 ===============");
        cuadrado1.calcularArea();
        cuadrado1.calcularPerimetro();
        System.out.println("****************************************");
        
        System.out.println("\n============= Rectangulo 1 ===============");
        rectangulo1.calcularArea();
        rectangulo1.calcularPerimetro();
        System.out.println("****************************************");
        
        System.out.println("\n============= Triangulo 1 ===============");
        triangulo1.calcularArea();
        triangulo1.calcularPerimetro();
        
        
        //los metodos especificos de triangulo rectangulo
        System.out.println("El hipotenusa de triangulo que " + triangulo1.toString() + " es: " +triangulo1.calcularHipotenusa());
        triangulo1.comprobarTipoDeRectangulo();
        
        System.out.println("\n======================================");
        //crear objetos con polimorfismo
        FiguraGeometrica figuraGeometrica;
        
        System.out.println("\n============= Ciculo 2 ===============");
        figuraGeometrica = new Circulo(13, "Verde");
        figuraGeometrica.calcularArea();
        figuraGeometrica.calcularPerimetro();

        
        System.out.println("\n============= Cuadrado 2 ===============");
        figuraGeometrica = new Cuadrado(11, "negro");
        figuraGeometrica.calcularArea();
        figuraGeometrica.calcularPerimetro();

        
        System.out.println("\n============= Rectangulo 2 ===============");
        figuraGeometrica = new Rectangulo(15, 10, "blanco");
        figuraGeometrica.calcularArea();
        figuraGeometrica.calcularPerimetro();
        
        System.out.println("\n============= Triangulo 2 ===============");
        figuraGeometrica = new TrianguloRectangulo(20, 10, "rojo");
        figuraGeometrica.calcularArea();
        figuraGeometrica.calcularPerimetro();
        
        //comprobar si el metodos especificos funciona con polimorfismo ( no funciona)
//        System.out.println("El hipotensuda de triangulo numero 2 es: " + figuraGeometrica.calcularHipotenusa());
//        figuraGeometrica.comprobarTipoDeRectangulo();
        
    }
    
}
