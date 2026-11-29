package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.util.ArrayList;

public class RegistroServicioDeRenta {
    private int m_id;
    private int m_idCliente;
    private String m_nombreEvento;
    private ArrayList<String> m_foliosBienes;
    private Horarios m_horarios;
    private Tarifas m_tarifas;
    private int m_estado;

    

    public RegistroServicioDeRenta(int m_id, int m_idCliente, String m_nombreEvento,
            ArrayList<String> m_foliosBienes, Horarios m_horarios, Tarifas m_tarifas, int m_estado) {
        this.m_id = m_id;
        this.m_idCliente = m_idCliente;
        this.m_nombreEvento = m_nombreEvento;
        this.m_foliosBienes = m_foliosBienes;
        this.m_horarios = m_horarios;
        this.m_tarifas = m_tarifas;
        this.m_estado = m_estado;
    }

    public RegistroServicioDeRenta() {
        this.m_foliosBienes = new ArrayList<String>();
    }

    public int getId() {
        return m_id;
    }
    public void setId(int m_id) {
        this.m_id = m_id;
    }
    public int getIdCliente() {
        return m_idCliente;
    }

    public void setIdCliente(int m_idCliente){
        this.m_idCliente = m_idCliente;
    }

    public void setNombreCliente(int m_id) {
        this.m_id = m_id;
    }
    public String getNombreEvento() {
        return m_nombreEvento;
    }
    public void setNombreEvento(String m_nombreEvento) {
        this.m_nombreEvento = m_nombreEvento;
    }
    public ArrayList<String> getFoliosBienes() {
        return m_foliosBienes;
    }
    public void setFoliosBienes(ArrayList<String> m_foliosBienes) {
        this.m_foliosBienes = m_foliosBienes;
    }
    public Horarios getHorarios() {
        return m_horarios;
    }
    public void setHorarios(Horarios m_horarios) {
        this.m_horarios = m_horarios;
    }
    public Tarifas getTarifas() {
        return m_tarifas;
    }
    public void setTarifas(Tarifas m_tarifas) {
        this.m_tarifas = m_tarifas;
    }
    public int getEstado() {
        return m_estado;
    }
    public void setEstado(int m_estado) {
        this.m_estado = m_estado;
    }

    
}
