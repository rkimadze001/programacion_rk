/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio24;

/**
 * Programa: tiene tres subclases de superclase Producto, luego crea objetos de estes clases y muestra en la pantalla.
 * @author RusudanKimadze
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //creamos objetos de cada subclase
        ProductoCongelado pollo = new ProductoCongelado("2027-12-12", 15000, 3);
        ProductoFresco banana = new ProductoFresco("2026-12-12", 12000, "2026-12-1", "Guatemala");
        ProductoRefrigerado fresa = new ProductoRefrigerado("2027-01-12", 13000, 458900);
        
        //mostramos los productos
        System.out.println("==============================================");
        System.out.println("             Producto Cogelado                ");
        System.out.println("==============================================");
        System.out.println(pollo.toString());
        
        System.out.println("==============================================");
        System.out.println("              Producto Fresco                 ");
        System.out.println("==============================================");
        System.out.println(banana.toString());

        System.out.println("==============================================");
        System.out.println("            Producto Refrigerado              ");
        System.out.println("==============================================");
        System.out.println(fresa.toString());
    }
    
}
