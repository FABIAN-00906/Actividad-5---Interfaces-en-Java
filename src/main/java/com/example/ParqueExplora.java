package com.example;

public class ParqueExplora implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("8:30 AM - 5:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Boleta pagada o entrada gratuita ciertos días";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Interactuar con experimentos científicos");
    }
}