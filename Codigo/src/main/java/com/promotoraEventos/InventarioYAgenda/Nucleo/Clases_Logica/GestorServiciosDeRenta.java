package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.time.LocalDateTime;
import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.RegistroServicioDeRenta_Repository;


public class GestorServiciosDeRenta{

    private RegistroServicioDeRenta_Repository registroServicioDeRenta_Repository;

    public GestorServiciosDeRenta(RegistroServicioDeRenta_Repository registroServicioDeRentaRepository) {
        this.registroServicioDeRenta_Repository = registroServicioDeRentaRepository;
    }


    public void AgregarTarifaExtraARegistro(int id, double tarifa){
        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);
        registro.getTarifas().getTarifasExtras().add(tarifa);
        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);
    }

    public void EliminarTarifaExtraARegistro(int id, double tarifa){
        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);
        ArrayList<Double> tarifasExtras = registro.getTarifas().getTarifasExtras();

        for(int i = 0;i < tarifasExtras.size();i++){
            if (tarifasExtras.get(i) == tarifa) {
                tarifasExtras.remove(i);
                break;
            }
        }

        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);

    }


    public ArrayList<RegistroServicioDeRenta> ObtenerTodos(){
        return registroServicioDeRenta_Repository.ObtenerTodos();
    }


    public RegistroServicioDeRenta ObtenerPorId(int id){
        return registroServicioDeRenta_Repository.ObtenerPorId(id);
    }

    public void RegistrarNuevoServicioDeRenta(int idCliente, String evento, LocalDateTime inicio, LocalDateTime finalEvento,
        /* */                                                    LocalDateTime montaje, LocalDateTime desmontaje){
        RegistroServicioDeRenta nuevoRegistro = new RegistroServicioDeRenta();

        nuevoRegistro.setIdCliente(idCliente);
        nuevoRegistro.setNombreEvento(evento);

        Horarios nuevosHorarios = new Horarios(inicio, finalEvento, montaje, desmontaje);

        nuevoRegistro.setHorarios(nuevosHorarios);

        Tarifas nuevasTarifas = new Tarifas();
        
        nuevoRegistro.setTarifas(nuevasTarifas);


        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(nuevoRegistro);
        
     
    }

    public void EliminarRegistroServicioDeRenta(int id){

        if (registroServicioDeRenta_Repository.ExistePorId(id)) {

            RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);

            registroServicioDeRenta_Repository.EliminarRegistroServicioDeRenta(registro);
        }

    }


    public void AgregarBienPrestado(int id, String folio){
        
        if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);


        if ( !(registro.getEstado() == 0) ) {
            throw new  IllegalArgumentException("Registro ya no esta en proceso de cotizacion");
        }

        if(registro.getFoliosBienes().contains(folio)){
            throw new IllegalArgumentException("Bien de alquiler ya prestado a este registro");
        }

        registro.getFoliosBienes().add(folio);
        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);

    }

    public void EliminarBienPrestado(int id, String folio){
        
        if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);

        if ( !(registro.getEstado() == 0) ) {
            throw new  IllegalArgumentException("Registro ya no esta en proceso de cotizacion");
        }

        if( !(registro.getFoliosBienes().contains(folio)) ){
            throw new IllegalArgumentException("Bien de alquiler no estaba siendo prestado");
        }

        registro.getFoliosBienes().remove(folio);

        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);
        

    }


    public void ConfirmarServicioEnCotizacion(int id){

         if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);
        
        if (!(registro.getEstado() == 0)) {
            throw new IllegalArgumentException("Registro no en estado de cotizacion");
        }

        registro.setEstado(1);

        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);
    }

    public void FinalizarRegistroConfirmado(int id){
        
        if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);

        if ( !(registro.getEstado() == 2) ) {
            throw new IllegalArgumentException("Registro no en estado confirmado");            
        }
        
        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);
    }

    public void ActualizarClienteYEvento(int id, int idCliente, String evento){

        if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);

        if ( !(registro.getEstado() == 0) ){
            throw new IllegalArgumentException("Registro ya finalizado");
        }

        registro.setIdCliente(idCliente);
        registro.setNombreEvento(evento);

        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);

    }

    public void ActualizarHorarios(int id, LocalDateTime inicio, 
        /**/                                            LocalDateTime fin, LocalDateTime montaje, LocalDateTime desmontaje){

        if (!registroServicioDeRenta_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el registro");
        }

        RegistroServicioDeRenta registro = registroServicioDeRenta_Repository.ObtenerPorId(id);
            
        Horarios horariosNuevos = new Horarios(inicio, fin, montaje, desmontaje);
        registro.setHorarios(horariosNuevos);
        
        registroServicioDeRenta_Repository.GuardarRegistroServicioDeRenta(registro);

    }

}
