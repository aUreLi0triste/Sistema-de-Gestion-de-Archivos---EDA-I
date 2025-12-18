/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoDocs;

/**
 *
 * @author aUreLi0
 */
public class ListaSimpleDocumento {
    public NodoDocs cabeza;

    public ListaSimpleDocumento() {
        cabeza = null;
    }

    public void agregar(Documento doc) {
        NodoDocs nuevo = new NodoDocs(doc);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoDocs actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public String mostrar() {
        String cad="";
        NodoDocs actual = cabeza;
        while (actual != null) {
            cad = cad+actual.documento.mostrar()+"\n";
            actual = actual.siguiente;
        }
        return cad;
    }
}
