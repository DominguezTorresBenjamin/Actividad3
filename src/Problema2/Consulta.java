package Problema2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Consulta {
    private LocalDate fecha;
    private List<Sintoma> sintomas;
    private List<String> diagnosticos;
    private Receta receta;

    public Consulta(LocalDate fecha) {
        this.fecha = fecha;
        this.sintomas = new ArrayList<>();
        this.diagnosticos = new ArrayList<>();
        this.receta = new Receta(); // composición
    }

    public void agregarSintoma(String desc, float temp, float peso, float altura) {
        sintomas.add(new Sintoma(desc, temp, peso, altura));
    }

    public void agregarDiagnostico(String diagnostico) {
        diagnosticos.add(diagnostico);
    }

    public Receta getReceta() {
        return receta;
    }

    @Override
    public String toString() {
        return "Fecha: " + fecha +
                "\nSintomas: " + sintomas +
                "\nDiagnosticos: " + diagnosticos +
                "\nReceta:\n" + receta;
    }
}