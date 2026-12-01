package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorUsuarios;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Usuario;

@Component 
public class UsuarioService {
    
    private GestorUsuarios gestorUsuarios;

    public UsuarioService(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
    }

    public void AgregarNuevoUsuario(String nombre, String contraseña, String rol){
        gestorUsuarios.CrearUsuario(nombre, contraseña, rol);
    }

    public void EliminarUsuarioPorId(String nombre){
        gestorUsuarios.EliminarUsuario(nombre);
    }

    public void ActualizarUsuario(String nombre, String contraseña, String rol){
        gestorUsuarios.ActualizarUsuario(nombre, contraseña, rol);
    }
    
    public ArrayList<Usuario> ObtenerTodos(){
        return gestorUsuarios.ObtenerTodosLosUsuarios();
    }

    public Usuario ObtenerPorNombre(String nombre){
        return gestorUsuarios.ObtenerPorNombre(nombre);
    }

    public boolean ValidarUsuario(String nombre, String contraseña){
        return gestorUsuarios.ValidarUsuario(nombre,contraseña);
    }

    public String ObtenerRolUsuario(String nombre){
        return gestorUsuarios.ObtenerRolUsuario(nombre);
    }

}
