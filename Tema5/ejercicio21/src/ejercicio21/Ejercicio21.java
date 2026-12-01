/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio21;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author ruskakimadze
 */
public class Ejercicio21 {

    static boolean esCreado = false;
    static int clave = 0;

    /**
     * El metodo para pedir el numero a usuario y devolver este numero
     *
     * @return
     */
    public static int pedirNumero() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();
    }

    /**
     * El metodo para pedir el dinero typo float a usuario y deveolver este
     * valor
     *
     * @return
     */
    public static float pedirDinero() {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextFloat();
    }

    /**
     * el metodo que pasamos numeroMenu y objeto cuenta y hace operaciones
     * depende que es el numero de menu que entraga usuario
     *
     * @param numeroMenu
     * @param cuenta
     */
    public static void calcular(int numeroMenu, CuentaClave cuentaClave) {
        switch (numeroMenu) {
            case 1:
                cuentaClave.setSaldo(0);
                System.out.println("Por favor elige un calve para cuenta: ");
                clave = pedirNumero();
                cuentaClave.setClave(clave);
                
                System.out.println("Tu cuenta vacia es creado!");
                esCreado = true;
                break;
            case 2:
                System.out.println("Por favor entra dinero para crear cuenta:");
                float saldoInicial = pedirDinero();
                cuentaClave.setSaldo(saldoInicial);
                System.out.println("Ahora favor elige un calve para cuenta: ");
                clave = pedirNumero();
                cuentaClave.setClave(clave);
                
                System.out.println("Tu cuenta es creado!");
                esCreado = true;
                break;
            case 3:
                if (esCreado) {
                    System.out.println("Entra candidad para ingresar dinero:");
                    float dineroParaIngresar = pedirDinero();
                    cuentaClave.ingresar(dineroParaIngresar);
                } else {
                    System.out.println("Operacion no es posible, primero tienes que crear cuenta. (elije 1 o 2)");
                }

                break;
            case 4:
                if (esCreado) {
                    System.out.println("Entra candidad para sacar dinero:");
                    float dineroParaSacar = pedirDinero();
                    cuentaClave.extraer(dineroParaSacar);

                } else {
                    System.out.println("Operacion no es posible, primero tienes que crear cuenta.");
                }
                break;

            case 5:
                if(esCreado){
                    System.out.println("Mostramos tu cuenta:");
                    System.out.println(cuentaClave.toString());
                  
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
    public static void mostrarMenu() {
        System.out.println("------------------------------");
        System.out.println("MENU: elige tu operacion:");
        System.out.println("------------------------------");

        System.out.println("1. Crear cuenta vacía. "
                + "\n2. Crear cuenta con saldo inicial. "
                + "\n3. Ingresar dinero. "
                + "\n4. Sacar dinero. "
                + "\n5. Ver saldo. "
                + "\n6. Salir.");
    }

    public static void main(String[] args) {

        //inicialisar y declarar variable y objeto
        int numeroDeMenu = 0;
        CuentaClave cuentaClave = new CuentaClave();

        do {
            //llamar metodo para mostrar menu
            mostrarMenu();
            //controlamos que el usuario entra solamente numeros
            try {
                //pedir numero de menu a usuario
                numeroDeMenu = pedirNumero();
                //llamar metodo apra calcular resultado
                calcular(numeroDeMenu, cuentaClave);
            } catch (InputMismatchException e) {
                System.out.println("Por favor, introduce solo numeros!!!");
            }

            //bucle funciona hasta que el usuario entra numero 6   
        } while (numeroDeMenu != 6);

    }
}
