package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorServiciosDeRenta;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.RegistroServicioDeRenta;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.TeleOperador;

@Component 
public class RegistroServicioDeRentaService {
    
    private  GestorServiciosDeRenta gestorServiciosDeRenta;
    private  TeleOperador teleOperador;

    

    public RegistroServicioDeRentaService(GestorServiciosDeRenta gestorServiciosDeRenta, TeleOperador teleOperador) {
        this.gestorServiciosDeRenta = gestorServiciosDeRenta;
        this.teleOperador = teleOperador;
    }

    public void RegistrarNuevoServicio(Integer cliente, String evento, LocalDateTime inicioEvento,
        /* */                                              LocalDateTime finalEvento, LocalDateTime montaje, LocalDateTime desmontaje){

        if(teleOperador.ValidarDatosServicioDeRenta(evento, inicioEvento, finalEvento, montaje, desmontaje) == false){
            throw new IllegalArgumentException("Datos del evento no validos");
        }
        
        gestorServiciosDeRenta.RegistrarNuevoServicioDeRenta(cliente, evento, inicioEvento, finalEvento, montaje, desmontaje);
        

    }

    public ArrayList<RegistroServicioDeRenta> ObtenerTodosLosRegistros(){
        return gestorServiciosDeRenta.ObtenerTodos();
    }

    public RegistroServicioDeRenta ObtenerPorID(int id){
        return gestorServiciosDeRenta.ObtenerPorId(id);
    }


    public void AgregarTarifaExtra(int registroId, double tarifa){
        gestorServiciosDeRenta.AgregarTarifaExtraARegistro(registroId, tarifa);
    }

    public void EliminarTarifaExtra(int registroId, double tarifa){
        gestorServiciosDeRenta.EliminarTarifaExtraARegistro(registroId, tarifa);
    }

    public void EliminarRegistroServicioDeRenta(int id){
        gestorServiciosDeRenta.EliminarRegistroServicioDeRenta(id);
    }

    public  void ConfirmarRegistroEnCotizacion(int id){
        gestorServiciosDeRenta.ConfirmarServicioEnCotizacion(id);
    }

    public void FinalizarRegistroConfirmado(int id){
         gestorServiciosDeRenta.FinalizarRegistroConfirmado(id);
    }

    public void  AgregarNuevoBienPrestado(int id, String folio){
         gestorServiciosDeRenta.AgregarBienPrestado(id, folio);
    }

    public void EliminarBienPrestado(int id, String folio){
         gestorServiciosDeRenta.EliminarBienPrestado(id, folio);
    }

}
