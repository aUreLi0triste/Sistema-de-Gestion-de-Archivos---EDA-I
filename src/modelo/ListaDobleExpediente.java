/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoExpediente;

/**
 *
 * @author aUreLi0
 */
public class ListaDobleExpediente {
    public NodoExpediente primero;
    public NodoExpediente ultimo;

    public ListaDobleExpediente() {
        this.primero = null;
        this.ultimo = null;
    }


    public void agregarFinal(Expediente exp) {
        NodoExpediente nuevo = new NodoExpediente(exp);
        if (primero == null) {
            primero = ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            ultimo = nuevo;
        }
    }
    
    
    public Interesado buscarEleme(String dni) {
        NodoExpediente actual = primero;
        while (actual != null) {
            if (dni.equalsIgnoreCase(actual.elemento.interesado.dni)) {
                return actual.elemento.interesado;
            }
            actual = actual.siguiente;
        }
        return null;

    }
    
    
}
