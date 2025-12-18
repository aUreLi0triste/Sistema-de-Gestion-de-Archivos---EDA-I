/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Nodos;

import modelo.Seguimiento;

/**
 *
 * @author aUreLi0
 */
public class NodoSeguimiento {
    public Seguimiento elemento;
    public NodoSeguimiento siguiente;

    public NodoSeguimiento(Seguimiento elemento) {
        this.elemento = elemento;
        this.siguiente = null;
    }
}
