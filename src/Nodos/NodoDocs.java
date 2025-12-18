/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Nodos;

import modelo.Documento;

/**
 *
 * @author aUreLi0
 */
public class NodoDocs {
    public Documento documento;
    public NodoDocs siguiente;

    public NodoDocs(Documento documento) {
        this.documento = documento;
        this.siguiente = null;
    }
}
