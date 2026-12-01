package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.Usuario_Repository;

public class GestorUsuarios {

    private Usuario_Repository usuario_Repository;

    public GestorUsuarios(Usuario_Repository usuario_Repository) {
        this.usuario_Repository = usuario_Repository;
    }

    public void CrearUsuario(String nombre, String contraseña, String rol){
        
        if ( !(rol.equals("Administrador")) && !(rol.equals("Tele operador")) && !(rol.equals("Empleado")) ) {
            throw new IllegalArgumentException("Rol no valido");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(nombre);
        nuevoUsuario.setRol(rol);
        nuevoUsuario.setContraseña(contraseña);

        usuario_Repository.GuardarUsuario(nuevoUsuario);
    }

    public void EliminarUsuario(String nombre){

        if (!usuario_Repository.ExistePorId(nombre)) {
            throw new IllegalArgumentException("Usuario no existe");
        }
        
        Usuario usuario = usuario_Repository.ObtenerPorId(nombre);

        if (usuario.getRol() == "Administrador") {
            throw new IllegalArgumentException("No se puede borrar un administrador");
        }

        usuario_Repository.EliminarUsuario(usuario);

    }

    public ArrayList<Usuario> ObtenerTodosLosUsuarios(){
        return usuario_Repository.ObtenerTodos();
    }

    public Usuario ObtenerPorNombre(String nombre){
        return usuario_Repository.ObtenerPorId(nombre);
    }

    public boolean ValidarUsuario(String nombre, String contraseña){
        if (!usuario_Repository.ExistePorId(nombre)) {
            return false;
        }

        Usuario usuario = usuario_Repository.ObtenerPorId(nombre);

        if (usuario.getContraseña().equals(contraseña)) {
            return true;
        }else{
            return false;
        }

    }

    public String ObtenerRolUsuario(String nombre){

        if (!usuario_Repository.ExistePorId(nombre)) {
            throw new IllegalArgumentException("No existe el usuario");
        }

        Usuario usuario = usuario_Repository.ObtenerPorId(nombre);
        return usuario.getRol();
    }

    public void ActualizarUsuario(String nombre, String contraseña, String rol){
        
        if (!usuario_Repository.ExistePorId(nombre)) {
            throw new IllegalArgumentException("Usuario no existe");
        }
        
        Usuario usuarioActualizandose = usuario_Repository.ObtenerPorId(nombre);

        if ( !(rol == "Administrador") && !(rol == "Tele operador") && !(rol == "Empleado") ) {
            throw new IllegalArgumentException("Rol no valido");
        }
        
        usuarioActualizandose.setNombre(nombre);
        usuarioActualizandose.setContraseña(contraseña);
        usuarioActualizandose.setRol(rol);
        
        usuario_Repository.GuardarUsuario(usuarioActualizandose);

    }

}
