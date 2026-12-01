/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio20;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * programa: simule el funcionamiento de un cajero automático.
 * @author RusudanKimadze
 */
public class Ejercicio20 {
    
    static boolean esCreado = false;
    
    /**
     * El metodo para pedir el numero de menu a usuario y devolver este numero
     * @return 
     */
    public static int pedirNumeroDeMenu(){
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();        
    }
    
    /**
     * El metodo para pedir el dinero typo float a usuario y deveolver este valor
     * @return 
     */
    public static float pedirDinero(){
        Scanner entrada = new Scanner(System.in);
        return entrada.nextFloat();
    }
    

    /**
     * el metodo que pasamos numeroMenu y objeto cuenta y hace operaciones depende 
     * que es el numero de menu que entraga usuario
     * @param numeroMenu
     * @param cuenta 
     */
    public static void calcular(int numeroMenu, Cuenta cuenta){
            
        switch(numeroMenu){
            case 1:   
                cuenta.setSaldo(0);
                System.out.println("Tu cuenta vacia es creado!");
                esCreado = true;
                break;
            case 2:
                System.out.println("Por favor entra dinero para crear cuenta:");
                float saldoInicial = pedirDinero();
                cuenta.setSaldo(saldoInicial);
                System.out.println("Tu cuenta es creado!");
                esCreado = true;
                break;
            case 3:
                if(esCreado){
                    System.out.println("Entra candidad para ingresar dinero:");
                    float dineroParaIngresar = pedirDinero();
                    cuenta.ingresar(dineroParaIngresar);
                }else{
                    System.out.println("Operacion no es posible, primero tienes que crear cuenta. (elije 1 o 2)");
                }
                
                break;
            case 4:
                if(esCreado){
                    System.out.println("Entra candidad para sacar dinero:");
                    float dineroParaSacar = pedirDinero();
                    cuenta.extraer(dineroParaSacar);
                  
                }else{
                    System.out.println("Operacion no es posible, primero tienes que crear cuenta.");
                }
                break;
                
            case 5:
                if(esCreado){
                    System.out.println("Mostramos tu cuenta:");
                    System.out.println(cuenta.toString());
                  
                }else{
                    System.out.println("Cuenta no esta creado.");
                }
                break;
            case 6: 
                System.out.println("Salimos de menu!! Adios!");
                break;
            default:
                System.out.println("Por favor entra un numero entre 1 y 6.");
                
        }
    } 
    
    /**
     * El metodo para mostrar menu de operaciones
     */
    public static void mostrarMenu(){
        System.out.println("------------------------------");
        System.out.println("MENU: elige tu operacion:");
        System.out.println("------------------------------");

        System.out.println("1. Crear cuenta vacía. "
                + "\n2. Crear cuenta con saldo inicial. "
                + "\n3. Ingresar dinero. "
                +"\n4. Sacar dinero. "
                + "\n5. Ver saldo. "
                + "\n6. Salir.");
    }
    
    public static void main(String[] args) {
        
       //inicialisar y declarar variable y objeto
       int numeroDeMenu = 0;
       Cuenta cuenta = new Cuenta();
       
       do{
           //llamar metodo para mostrar menu
           mostrarMenu();
           //controlamos que el usuario entra solamente numeros
           try{
               //pedir numero de menu a usuario
               numeroDeMenu = pedirNumeroDeMenu();
               //llamar metodo apra calcular resultado
               calcular(numeroDeMenu, cuenta);
           }catch(InputMismatchException e){
               System.out.println("Por favor, introduce solo numeros!!!");
           }
         
        //bucle funciona hasta que el usuario entra numero 6   
       }while(numeroDeMenu!= 6);
        
    }
    
}
