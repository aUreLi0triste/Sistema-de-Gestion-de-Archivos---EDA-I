/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author aUreLi0
 */
public class Interesado {
    public String dni;
    public String nombre;
    public String telefono;
    public String email;
    public String tipo;

    public Interesado(String dni, String nombre, String telefono, String email, String tipo) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.tipo = tipo;
    }
    
    public boolean esIgual(Interesado otro){
        //en caso sea TODO IGUAL retorna true
        return this.dni.equals(otro.dni) &&
           this.nombre.equals(otro.nombre) &&
           this.telefono.equals(otro.telefono) &&
           this.email.equals(otro.email) &&
           this.tipo.equals(otro.tipo);
    }


}
