package com.promotoraEventos.InventarioYAgenda.AccesoDB.config;

import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.BienDeAlquilerService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.ClienteService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.RegistroServicioDeRentaService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.ReporteDeDañosService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.UsuarioService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorClientes;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorInventario;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorReportesDeDaños;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorServiciosDeRenta;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorUsuarios;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.TeleOperador;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.BienDeAlquiler_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Cliente_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.RegistroServicioDeRenta_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.ReporteDeDaños_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Usuario_Repository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NucleoConfig {

    @Bean
    public GestorUsuarios gestorUsuarios(Usuario_Repository usuarioRepository) {
        return new GestorUsuarios(usuarioRepository);
    }

    @Bean
    public UsuarioService usuarioService(GestorUsuarios gestorUsuarios) {
        return new UsuarioService(gestorUsuarios);
    }

    @Bean 
    public GestorInventario gestorInventario(BienDeAlquiler_Repository bienDeAlquiler_Repository){
        return new GestorInventario(bienDeAlquiler_Repository);
    }

    @Bean 
    public BienDeAlquilerService bienDeAlquilerService(GestorInventario gestorInventario){
        return new BienDeAlquilerService(gestorInventario);
    }

    @Bean 
    public GestorReportesDeDaños gestorReportesDeDaños(ReporteDeDaños_Repository reporteDeDaños_Repository){
        return new  GestorReportesDeDaños(reporteDeDaños_Repository);
    }

    @Bean
    public ReporteDeDañosService reporteDeDañosService(GestorReportesDeDaños gestorReportesDeDaños, GestorInventario gestorInventario){
        return new ReporteDeDañosService(gestorReportesDeDaños,gestorInventario);
    }

    @Bean
    public GestorClientes gestorClientes(Cliente_Repository cliente_Repository){
        return new GestorClientes(cliente_Repository);
    }

    @Bean
    public ClienteService clienteService(GestorClientes gestorClientes){
        return new ClienteService(gestorClientes);
    }

    @Bean
    public RegistroServicioDeRentaService registroServicioDeRentaService(GestorServiciosDeRenta gestorServiciosDeRenta, TeleOperador teleOperador){
        return  new RegistroServicioDeRentaService(gestorServiciosDeRenta, teleOperador);
    }

    @Bean 
    public TeleOperador teleOperador(){
        return new TeleOperador();
    }

    @Bean 
    public GestorServiciosDeRenta gestorServiciosDeRenta(RegistroServicioDeRenta_Repository registroServicioDeRenta_Repository){
        return new GestorServiciosDeRenta(registroServicioDeRenta_Repository);
    }

}