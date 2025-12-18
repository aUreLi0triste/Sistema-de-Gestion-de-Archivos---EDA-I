/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoSeguimiento;


/**
 *
 * @author aUreLi0
 */
public class ListaSimpleSeguimiento {
    public NodoSeguimiento cabeza;

    public ListaSimpleSeguimiento() {
        this.cabeza = null;
    }

    public void agregar(Seguimiento s) {
        NodoSeguimiento nuevo = new NodoSeguimiento(s);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoSeguimiento actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public String mostrar() {
        String cad="";
        NodoSeguimiento actual = cabeza;
        while (actual != null) {
            cad = cad+actual.elemento.mostrar()+"\n";
            actual = actual.siguiente;
        }
        return cad;
    }
}
