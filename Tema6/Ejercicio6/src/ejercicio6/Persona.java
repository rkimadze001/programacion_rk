/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio6;

/**
 *
 * @author ruskakimadze
 */
public class Persona implements Transformable{
    //atributos
    private String nombre;
    private String apellidos;
    private String alias;

    //constructores
    public Persona() {
        this.nombre = "";
        this.apellidos = "";
        this.alias = "";
    }

    public Persona(String nombre, String apellidos, String alias) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.alias = alias;
    }

    //metodos
    //getters y setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getAlias() {
        return alias;
    }

    //los metodos de interface
    @Override
    public String concatenarTodo() {
        return this.nombre + "#" + this.apellidos + "#" + this.alias;
    }

    @Override
    public String obtenerIniciales() {
        String iniciales = "";
        if (!this.nombre.isEmpty()) {
            iniciales += this.nombre.charAt(0);
        }
        if (!this.apellidos.isEmpty()) {
            iniciales += this.apellidos.charAt(0);
        }
        if (!this.alias.isEmpty()) {
            iniciales += this.alias.charAt(0);
        }
        return iniciales;
    }

    @Override
    public void contarVocales() {
        String todo = (this.nombre + this.apellidos + this.alias).toLowerCase();
        String vocales = "aeiouáéíóúü";
        int contador = 0;
        for (int i = 0; i < todo.length(); i++) {
            if (vocales.indexOf(todo.charAt(i)) != -1) {
                contador++;
            }
        }
        System.out.println("La persona " + this.nombre + " tiene " + contador + " vocales");
    }

    @Override
    public String obtenerCadenaMasLarga() {
        String masLarga = this.nombre;
        if (this.apellidos.length() > masLarga.length()) {
            masLarga = this.apellidos;
        }
        if (this.alias.length() > masLarga.length()) {
            masLarga = this.alias;
        }
        return masLarga;
    }

    @Override
    public boolean buscarCadena(String cadena) {
        return this.nombre.equals(cadena) || this.apellidos.equals(cadena) || this.alias.equals(cadena);
    }


    //toString

    @Override
    public String toString() {
        return "El nombre es " + this.nombre +
                "\nLos apellidos son " + this.apellidos +
                "\nEl alias es " + this.alias;
    }
}
