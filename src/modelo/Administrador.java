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
public class Administrador {

    public ListaDobleExpediente listaExpedientes;
    public ArbolExpedientes arbolExpedientes;
    public ListaCircularExpediente listaAlertas;
    public PilaExpedientes pilaHistorial;
    public PilaExpFinalizados pilaFinalizados;

    //COLAS...
    public Dependencia mesaPartes; //1
    public Dependencia secretaria; //2
    public Dependencia direccion; //3
    public Dependencia facultad; //4
    public Dependencia atencion; //5

    public Administrador() {
        this.listaExpedientes = new ListaDobleExpediente();

        this.mesaPartes = new Dependencia("D001", "Mesa de partes");
        this.secretaria = new Dependencia("D002", "Secretaria Academica");
        this.direccion = new Dependencia("D003", "Direccion Academica");
        this.facultad = new Dependencia("D004", "Facultad");
        this.atencion = new Dependencia("D005", "Atencion al Cliente");

        this.arbolExpedientes = new ArbolExpedientes();
        this.listaAlertas = new ListaCircularExpediente();
        this.pilaHistorial = new PilaExpedientes();
        this.pilaFinalizados = new PilaExpFinalizados();
    }

    public void registrarHistorial(Expediente exp) {
        pilaHistorial.apilar(exp);
    }

    public void registrarFinalizado(Expediente expediente) {
        pilaFinalizados.apilar(expediente);
    }

    public void mostrarFinalizado() {
        pilaFinalizados.mostrar();
    }

    //SE TENDRIA QUE ACTIVAR CADA QUE SE SALE DEL MENU DE REGISTRAR EXPEDIENTE
    public void ordenarAlertas() {
        listaAlertas.OrdenarPrioridad();
    }

    public void IngresarAMesaPartes() {
        this.ordenarAlertas();
        this.listaAlertas.PasarACola(this.mesaPartes);

    }
    
    public void RegistarPredeterminado(){
        
        //String dni, String nombre, String telefono, String email, String tipo
        Interesado i1 = new Interesado("50000000","Jose","999888777","J@gmail.com","Externo");
        Interesado i2 = new Interesado("60000000","Diego","945671234","D@gmail.com","Trabajador Ulima");
        Interesado i3 = new Interesado("70000000","Flavia","938536600","F@gmail.com","Externo");
        Interesado i4 = new Interesado("80000000","Lucia","915678002","L@gmail.com","Externo");
        Interesado i5 = new Interesado("90000000","Julio","957778033","Ju@gmail.com","Trabajador Ulima");
        
        //Interesado interesado, String asunto, int prioridad
        Expediente e1 = new Expediente(i1,"Solicitud de Constancia",3);
        Expediente e2 = new Expediente(i2,"Informe tecnico",1);
        Expediente e3 = new Expediente(i3,"Revision de documento",2);
        Expediente e4 = new Expediente(i4,"Seguimiento de solicitud",1);
        Expediente e5 = new Expediente(i5,"Informe de Actividades",2);
        
        
        Expediente[] nuevos = {e1,e2,e3,e4,e5};
        
        for (int i = 0; i < nuevos.length; i++) {
            nuevos[i].setDondeEsta(mesaPartes);
            nuevos[i].agregarSeguimiento(mesaPartes);
        
            //agregando documento
            nuevos[i].agregarDocumeto(mesaPartes);
        
            registrarHistorial(nuevos[i]);
            listaExpedientes.agregarFinal(nuevos[i]);
            arbolExpedientes.insertar(nuevos[i]);
            listaAlertas.agregar(nuevos[i]);
            
        }
        
    }
    


    
      

}
