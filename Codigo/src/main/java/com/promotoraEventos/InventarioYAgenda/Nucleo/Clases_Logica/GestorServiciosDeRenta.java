package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class GestorServiciosDeRenta {

    public RegistroServicioDeRenta RegistrarNuevoServicioDeRenta(String cliente, String evento, LocalDateTime inicioEvento, LocalDateTime finalEvento,
        /* */                                                    LocalDateTime horaMontaje, LocalDateTime horaDesmontaje){
        RegistroServicioDeRenta nuevoRegistro = new RegistroServicioDeRenta();

        Horarios horarios = new Horarios(inicioEvento,finalEvento,horaMontaje,horaDesmontaje);

        nuevoRegistro.setHorarios(horarios);
        nuevoRegistro.setNombreCliente(cliente);
        nuevoRegistro.setNombreEvento(evento);


        return nuevoRegistro;
    }

    public RegistroServicioDeRenta AgregarBienPrestado(RegistroServicioDeRenta registro, String folio){
        
        if(registro.getFoliosBienes().contains(folio)){
            throw new IllegalArgumentException("Bien de alquiler ya prestado a este registro");
        }

        registro.getFoliosBienes().add(folio);
        return  registro;

    }

    public RegistroServicioDeRenta ConfirmarServicioEnCotizacion(RegistroServicioDeRenta registro){
        
        if (!(registro.getEstado() == 0)) {
            throw new IllegalArgumentException("Registro no en estado de cotizacion");
        }

        registro.setEstado(1);

        return registro;
    }

    public RegistroServicioDeRenta FinalizarRegistroConfirmado(RegistroServicioDeRenta registro){
        
        if ( !(registro.getEstado() == 2) ) {
            throw new IllegalArgumentException("Registro no en estado confirmado");            
        }
        
        return registro;
    }

    public void ActualizarDatosRegistro(RegistroServicioDeRenta registro, String cliente, String evento, ArrayList<String> folios, Horarios horarios, Tarifas tarifas){

        if (registro.getEstado() == 2){
            throw new IllegalArgumentException("Registro ya finalizado");
        }

        registro.setFoliosBienes(folios);
        registro.setHorarios(horarios);
        registro.setNombreCliente(cliente);
        registro.setNombreEvento(evento);

    }

}
