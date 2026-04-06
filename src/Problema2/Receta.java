package Problema2;

import java.util.ArrayList;
import java.util.List;

public class Receta {
    private List<String> listaMedicamentos;
    private List<String> listaRecomendaciones;

    public Receta() {
        listaMedicamentos = new ArrayList<>();
        listaRecomendaciones = new ArrayList<>();
    }

    public void agregarMedicamento(String medicamento) {
        listaMedicamentos.add(medicamento);
    }

    public void agregarRecomendacion(String recomendacion) {
        listaRecomendaciones.add(recomendacion);
    }

    @Override
    public String toString() {
        return "Medicamentos: " + listaMedicamentos +
                "\nRecomendaciones: " + listaRecomendaciones;
    }
}