package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

public class Presupuestador {

    public Tarifas AgregarTarifaExtra(Tarifas tarifas, double tarifaExtra){
        
        if(tarifaExtra <= 0){
            throw new IllegalArgumentException("Tarifa no valida");
        }

        tarifas.getTarifasExtras().add(tarifaExtra);

        return tarifas;
    }

    public Tarifas EliminarTarifaExtra(Tarifas tarifas, double tarifaEliminandose){

        validarTarifa(tarifaEliminandose);

        tarifas.getTarifasExtras().remove(tarifaEliminandose);
        return tarifas;
    }

    public Tarifas EstablecerTarifaOperativa(Tarifas tarifas, double tarifaOperativa){

        validarTarifa(tarifaOperativa);

        tarifas.setTarifaOperativa(tarifaOperativa);
        return tarifas;
    }

    private boolean validarTarifa(double tarifa){
        if(tarifa <= 0){
            throw new IllegalArgumentException("Tarifa no valida");
        }

        return true;

    }

}
