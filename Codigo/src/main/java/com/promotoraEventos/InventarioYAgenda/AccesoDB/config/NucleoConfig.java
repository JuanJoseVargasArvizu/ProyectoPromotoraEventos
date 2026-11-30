package com.promotoraEventos.InventarioYAgenda.AccesoDB.config;

import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.UsuarioService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorUsuarios;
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
}