package com.promotoraEventos.InventarioYAgenda.Nucleo.Repository;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Usuario;

public interface Usuario_Repository {
    public void GuardarUsuario(Usuario usuario);
    public void EliminarUsuario(Usuario usuario);
    public void ActualizarUsuario(Usuario usuario);
    public Usuario ObtenerPorId(String nombre);
    public ArrayList<Usuario> ObtenerTodos();
    public boolean ExistePorId(String nombre);
}
