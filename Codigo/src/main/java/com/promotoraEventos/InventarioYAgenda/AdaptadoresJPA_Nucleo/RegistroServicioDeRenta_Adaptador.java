package com.promotoraEventos.InventarioYAgenda.AdaptadoresJPA_Nucleo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Entidades.BienDeAlquilerEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.BienesPrestados_ServicioDeRenta;
import com.promotoraEventos.InventarioYAgenda.Entidades.ClienteEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.RegistroServicioDeRentaEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.TarifasExtras;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.BienDeAlquiler_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.BienesPrestados_ServicioDeRenta_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.Cliente_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.RegistroServicioDeRenta_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.TarifasExtras_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Horarios;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.RegistroServicioDeRenta;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Tarifas;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.RegistroServicioDeRenta_Repository;

@Component 
public class RegistroServicioDeRenta_Adaptador implements RegistroServicioDeRenta_Repository  {
    
    private RegistroServicioDeRenta_JPA_Repository registroServicioDeRenta_JPA_Repository;
    private BienesPrestados_ServicioDeRenta_JPA_Repository bienesPrestados_ServicioDeRenta_JPA_Repository;
    private TarifasExtras_JPA_Repository tarifasExtras_JPA_Repository;
    private Cliente_JPA_Repository cliente_JPA_Repository;
    private BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository;

    public RegistroServicioDeRenta_Adaptador(RegistroServicioDeRenta_JPA_Repository registroServicioDeRenta_JPA_Repository,
        /* */                               BienesPrestados_ServicioDeRenta_JPA_Repository bienesPrestados_ServicioDeRenta_JPA_Repository,
    /* */                                   TarifasExtras_JPA_Repository tarifasExtras_JPA_Repository,
/* */                                       Cliente_JPA_Repository cliente_JPA_Repository,
/* */                                       BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository) {

        this.registroServicioDeRenta_JPA_Repository = registroServicioDeRenta_JPA_Repository;
        this.bienesPrestados_ServicioDeRenta_JPA_Repository = bienesPrestados_ServicioDeRenta_JPA_Repository;
        this.tarifasExtras_JPA_Repository =  tarifasExtras_JPA_Repository;
        this.cliente_JPA_Repository = cliente_JPA_Repository;
        this.bienDeAlquiler_JPA_Repository = bienDeAlquiler_JPA_Repository;
    }

    @Override 
    public void GuardarRegistroServicioDeRenta(RegistroServicioDeRenta registro){

        if(registroServicioDeRenta_JPA_Repository.existsById(registro.getId())){
            ActualizarRegistroServicioDeRenta(registro);
        }else{
            RegistroServicioDeRentaEntidad entidadNueva = ConvertirObjetoRegistroAEntidad(registro);
            entidadNueva.setId(null);

            registroServicioDeRenta_JPA_Repository.save(entidadNueva);
            
        }



    }

    @Override 
    public void EliminarRegistroServicioDeRenta(RegistroServicioDeRenta registro){
        if(registroServicioDeRenta_JPA_Repository.existsById(registro.getId())){
            registroServicioDeRenta_JPA_Repository.deleteById(registro.getId());

        }

    }

    @Override 
    public void ActualizarRegistroServicioDeRenta(RegistroServicioDeRenta registro){

        RegistroServicioDeRentaEntidad entidadRegistro = ConvertirObjetoRegistroAEntidad(registro);
        registroServicioDeRenta_JPA_Repository.save(entidadRegistro);

        // TIENE UNA LOGICA MUY COMPLEJA, ASI QUE MEJOR SE EXTRAJO COMO METODO
        ActualizarTarifasExtrasEntidad(registro);
        ActualizarBienesPrestadosEntidad(registro);
        
        ConvertirBienesPrestadosAEntidades(registro);
        


        ArrayList<BienesPrestados_ServicioDeRenta> entidadesBienesPrestados = ConvertirBienesPrestadosAEntidades(registro);
        
        for(int i = 0;i< entidadesBienesPrestados.size(); i++){
            bienesPrestados_ServicioDeRenta_JPA_Repository.save(entidadesBienesPrestados.get(i));
        }



    }

    @Override 
    public RegistroServicioDeRenta ObtenerPorId(int id){

        RegistroServicioDeRentaEntidad entidad = registroServicioDeRenta_JPA_Repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        RegistroServicioDeRenta entidadConvertida = ConvertirEntidadAObjeto(entidad);
        return entidadConvertida;
    }

    @Override 
    public ArrayList<RegistroServicioDeRenta> ObtenerTodos(){

        ArrayList<RegistroServicioDeRenta> registros = new ArrayList<>();

        for (RegistroServicioDeRentaEntidad entidad : registroServicioDeRenta_JPA_Repository.findAll()) {

            RegistroServicioDeRenta entidadConvertida = ConvertirEntidadAObjeto(entidad);
            registros.add(entidadConvertida);

        } 

        return registros;

    }

    @Override 
    public boolean ExistePorId(int id){
        return registroServicioDeRenta_JPA_Repository.existsById(id);   
    }

    private void ActualizarTarifasExtrasEntidad(RegistroServicioDeRenta registro){
        Iterable<TarifasExtras> tarifasExtrasBD = tarifasExtras_JPA_Repository.findAll();


        Integer discriminanteMasAlto = 0;

        for (TarifasExtras tarifaExtra : tarifasExtrasBD) {

            discriminanteMasAlto = tarifaExtra.getDiscriminante();

            if (tarifaExtra.getRegistroServicioDeRentaEntidad().getId() == registro.getId()) {
                tarifasExtras_JPA_Repository.delete(tarifaExtra);
            }

        }

        ArrayList<Double> tarifasExtrasParaActualizar = registro.getTarifas().getTarifasExtras();
        RegistroServicioDeRentaEntidad registroEntidad = ConvertirObjetoRegistroAEntidad(registro);

        for(int i=0; i< tarifasExtrasParaActualizar.size();i++){
            TarifasExtras nuevaTarifa = new TarifasExtras(registroEntidad, discriminanteMasAlto, tarifasExtrasParaActualizar.get(i));
            tarifasExtras_JPA_Repository.save(nuevaTarifa);
            discriminanteMasAlto ++;
        }


    }

    private RegistroServicioDeRentaEntidad ConvertirObjetoRegistroAEntidad(RegistroServicioDeRenta registro){
        
        ClienteEntidad entidadCliente = cliente_JPA_Repository.findById(registro.getIdCliente())
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + registro.getIdCliente()));
        
        Integer id = registro.getId();
        String nombreEvento = registro.getNombreEvento();
        LocalDateTime inicioEvento = registro.getHorarios().getInicioEvento();
        LocalDateTime finalEvento = registro.getHorarios().getFinalEvento();
        LocalDateTime montaje = registro.getHorarios().getMontaje();
        LocalDateTime desmontaje = registro.getHorarios().getDesmontaje();
        Double tarifaOperativa = registro.getTarifas().getTarifaOperativa();
        Integer estado = registro.getEstado();


        RegistroServicioDeRentaEntidad entidad = new RegistroServicioDeRentaEntidad(id, entidadCliente, nombreEvento, inicioEvento,
        /**/                                                                        finalEvento, montaje, desmontaje, tarifaOperativa, estado);
        
        return entidad;

    }

    private ArrayList<BienesPrestados_ServicioDeRenta> ConvertirBienesPrestadosAEntidades(RegistroServicioDeRenta registro){
        
        RegistroServicioDeRentaEntidad entidadRegistro = registroServicioDeRenta_JPA_Repository.findById(registro.getId())
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + registro.getId()));

        ArrayList<String> folios = registro.getFoliosBienes();
        
        ArrayList<BienesPrestados_ServicioDeRenta> entidadesBienesPrestados = new ArrayList<>();

        for(int i = 0; i < folios.size();i++){

            String idEntidadBienDeAlquiler = folios.get(i);

            BienDeAlquilerEntidad bienEntidad = bienDeAlquiler_JPA_Repository.findById(idEntidadBienDeAlquiler)
            .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + idEntidadBienDeAlquiler));

            BienesPrestados_ServicioDeRenta entidadBienPrestado = new BienesPrestados_ServicioDeRenta(entidadRegistro,bienEntidad);

            entidadesBienesPrestados.add(entidadBienPrestado);
            
        }

        return entidadesBienesPrestados;

    }

    private RegistroServicioDeRenta ConvertirEntidadAObjeto(RegistroServicioDeRentaEntidad entidad){

        int id = entidad.getId();
        int idCliente = ObtenerIdCliente(entidad);
        String evento = entidad.getEvento();
        ArrayList<String> folios = ObtenerBienesPrestados(entidad);
        Horarios horarios = ObtenerHorarios(entidad);
        Tarifas tarifas = ObtenerTarifas(entidad);
        int estado = entidad.getEstado();

        RegistroServicioDeRenta registro = new RegistroServicioDeRenta(id, idCliente, evento, folios, horarios, tarifas, estado);
        return registro;
        
        
    }


    private ArrayList<String> ObtenerBienesPrestados(RegistroServicioDeRentaEntidad registro){
        Iterable<BienesPrestados_ServicioDeRenta> bienesPrestados = bienesPrestados_ServicioDeRenta_JPA_Repository.findAll();
        ArrayList<String> folios = new ArrayList<>();

        for (BienesPrestados_ServicioDeRenta entidad : bienesPrestados) {
            if (entidad.getIdRegistro() == registro) {
                folios.add(entidad.getBienDeAlquiler().getFolio());
            }
        }

        return folios;

    }

    private Tarifas ObtenerTarifas(RegistroServicioDeRentaEntidad registro){
        Iterable<TarifasExtras> tarifasExtrasEntidades = tarifasExtras_JPA_Repository.findAll() ;
        ArrayList<Double> tarifasExtras = new ArrayList<>();

        for (TarifasExtras entidad : tarifasExtrasEntidades) {
            if (entidad.getRegistroServicioDeRentaEntidad() == registro) {
                tarifasExtras.add(entidad.getTarifa());
            }
        }

        Tarifas tarifas = new Tarifas(tarifasExtras, registro.getTarifaOperativa());

        return tarifas;        
    }

    private Horarios ObtenerHorarios(RegistroServicioDeRentaEntidad registro){
        Horarios horarios = new Horarios(registro.getInicioEvento(), registro.getFinalEvento(), registro.getMontaje(), registro.getDesmontaje());
        return horarios;
    }

    private int ObtenerIdCliente(RegistroServicioDeRentaEntidad registro){
        return registro.getCliente().getId();   
    }

    private void ActualizarBienesPrestadosEntidad(RegistroServicioDeRenta registro) {
    List<String> foliosVigentes = registro.getFoliosBienes();

        for (BienesPrestados_ServicioDeRenta bienPrestado : bienesPrestados_ServicioDeRenta_JPA_Repository.findAll()) {
            Integer idRegEnFila = bienPrestado.getIdRegistro() != null
                    ? bienPrestado.getIdRegistro().getId()
                    : null;

            boolean perteneceARegistro = Objects.equals(idRegEnFila, registro.getId());
            String folioFila = bienPrestado.getBienDeAlquiler() != null
                    ? bienPrestado.getBienDeAlquiler().getFolio()
                    : null;

            if (perteneceARegistro && !foliosVigentes.contains(folioFila)) {
                bienesPrestados_ServicioDeRenta_JPA_Repository.delete(bienPrestado);
            }
        }

        ArrayList<BienesPrestados_ServicioDeRenta> entidadesBienesPrestados = ConvertirBienesPrestadosAEntidades(registro);
        for (BienesPrestados_ServicioDeRenta entidadBien : entidadesBienesPrestados) {
            bienesPrestados_ServicioDeRenta_JPA_Repository.save(entidadBien);
        }
}

}
