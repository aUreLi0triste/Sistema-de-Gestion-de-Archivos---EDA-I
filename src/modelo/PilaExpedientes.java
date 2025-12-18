/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoPilaExp;
import Nodos.NodoString;

/**
 *
 * @author aUreLi0
 */
public class PilaExpedientes {

    private Nodo tope;

    private class Nodo {
        Expediente dato;
        Nodo siguiente;
    }

    public boolean estaVacio() {
        return tope == null;
    }

    public void apilar(Expediente exp) {
        Nodo nuevo = new Nodo();
        nuevo.dato = exp;
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public Expediente desapilar() {
        if (estaVacio()) return null;
        Expediente temp = tope.dato;
        tope = tope.siguiente;
        return temp;
    }

}


