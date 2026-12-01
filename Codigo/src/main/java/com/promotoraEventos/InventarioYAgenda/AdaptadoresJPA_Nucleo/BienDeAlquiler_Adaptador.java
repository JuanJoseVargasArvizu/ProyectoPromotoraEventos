package com.promotoraEventos.InventarioYAgenda.AdaptadoresJPA_Nucleo;

import java.util.ArrayList;

import org.springframework.stereotype.Component;


import com.promotoraEventos.InventarioYAgenda.Entidades.BienDeAlquilerEntidad;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.BienDeAlquiler_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.BienDeAlquiler;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.BienDeAlquiler_Repository;

@Component 
public class BienDeAlquiler_Adaptador implements BienDeAlquiler_Repository {

    private BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository;

    

    public BienDeAlquiler_Adaptador(BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository) {
        this.bienDeAlquiler_JPA_Repository = bienDeAlquiler_JPA_Repository;
    }

    @Override
    public void GuardarBienDeAlquiler(BienDeAlquiler bien) {
        if (ExistePorId(bien.getFolio())) {
            ActualizarBienDeAlquiler(bien);
        }else{
            BienDeAlquilerEntidad BienConvertido = ConvertirObjetoBienAEntidad(bien);
            bienDeAlquiler_JPA_Repository.save(BienConvertido);
        }
    }

    @Override
    public void EliminarBienDeAlquiler(BienDeAlquiler bien) {
        
        if (ExistePorId(bien.getFolio())) {
            bienDeAlquiler_JPA_Repository.deleteById(bien.getFolio());
        }

    }

    @Override
    public void ActualizarBienDeAlquiler(BienDeAlquiler bien) {
        
        // AUN NO CONDICIONES

        BienDeAlquilerEntidad BienConvertido = ConvertirObjetoBienAEntidad(bien);
        bienDeAlquiler_JPA_Repository.save(BienConvertido);
    }

    @Override
    public BienDeAlquiler ObtenerPorId(String id) {

        BienDeAlquilerEntidad beinEntidad = bienDeAlquiler_JPA_Repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        BienDeAlquiler bienObtenido = ConvertirEntidadBienAObjeto(beinEntidad);
        return bienObtenido;
        
    }

    @Override
    public ArrayList<BienDeAlquiler> ObtenerTodos() {
        
        Iterable<BienDeAlquilerEntidad> entidadesBien = bienDeAlquiler_JPA_Repository.findAll();

        ArrayList<BienDeAlquiler> bienes = new ArrayList<>();

        for (BienDeAlquilerEntidad bienEntidad : entidadesBien) {
            
            bienes.add(ConvertirEntidadBienAObjeto(bienEntidad));

        }

        return bienes;
    }

    @Override
    public boolean ExistePorId(String folio) {
        return bienDeAlquiler_JPA_Repository.existsById(folio);
    }

    private BienDeAlquiler ConvertirEntidadBienAObjeto(BienDeAlquilerEntidad entidad){

        String folio = entidad.getFolio();
        
        String modelo = entidad.getModelo();
        int clasificacion = entidad.getClasificacion();
        double precioDeRentaPorDia = entidad.getPrecioRentaPorDia();
        int estado = entidad.getEstado();

        BienDeAlquiler bienConvertido =  new BienDeAlquiler(folio, modelo, clasificacion, precioDeRentaPorDia, estado);
        return bienConvertido;
    }

    private BienDeAlquilerEntidad ConvertirObjetoBienAEntidad(BienDeAlquiler objeto){
        
        String folio;

        if (objeto.getFolio() == "SIN_FOLIO") {
            folio = null;
        }else{
            folio = objeto.getFolio();
        }

        
        String modelo = objeto.getModelo();
        int clasificacion = objeto.getClasificacion();
        double precioDeRentaPorDia = objeto.getPrecioRentaPorDia();
        int estado = objeto.getEstado();

        BienDeAlquilerEntidad objetoConvertido = new BienDeAlquilerEntidad(folio, modelo, clasificacion, precioDeRentaPorDia, estado);
        return objetoConvertido;

    }
    
}
