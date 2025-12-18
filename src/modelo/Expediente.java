/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aUreLi0
 */
public class Expediente {
    public int idExpediente;
    public int prioridad; //1: alta, 2: media, 3: baja
    public Interesado interesado;
    public String asunto;
    public Documento documentoRef;
    public String fechaInicio;
    public String fechaFin;
    public ListaSimpleSeguimiento seguimiento;
    public ListaSimpleDocumento documentosResultado;
    public boolean estaFinalizado;
    public boolean ingresado;
    public Dependencia dondeEsta;
    public static int contador;

    public Expediente(Interesado interesado, String asunto, int prioridad) {
        this.idExpediente = 1000+contador;
        this.interesado = interesado;
        this.asunto = asunto;
        this.fechaInicio = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.prioridad = prioridad;
        this.documentoRef = new Documento(asunto+".pdf",interesado.nombre+" identificado con el DNI: "+interesado.dni+", solicita la emision de un trámite");
        
        this.seguimiento = new ListaSimpleSeguimiento();
        this.documentosResultado = new ListaSimpleDocumento();
        
        documentosResultado.agregar(documentoRef);
        contador++;
    }

    

    public void setDondeEsta(Dependencia dondeEsta) {
        this.dondeEsta = dondeEsta;
    }


    public void setIngresado(boolean ingresado) {
        this.ingresado = ingresado;
    }
    
    
    
    public void agregarSeguimiento(Dependencia nueva){
         
        Dependencia ubiActual = this.dondeEsta;
        this.setDondeEsta(nueva);
        Seguimiento s = new Seguimiento(ubiActual,nueva);
        
        seguimiento.agregar(s);
          
    }
    
    public void agregarDocumeto(Dependencia nueva){
        
        String descripcion = "Documento generado automáticamente por "+nueva.codigo;
        String titulo = "Revisado_por_"+nueva.nombre+".pdf";
        Documento doc = new Documento(titulo,descripcion);
        
        documentosResultado.agregar(doc); //nuevo docs!
        
    }

    
    
    
}
