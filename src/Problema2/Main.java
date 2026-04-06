package Problema2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Paciente p = new Paciente(
                "Carlos Lopez",
                "LOPC010101",
                LocalDate.of(2001, 1, 1)
        );

        Consulta c1 = new Consulta(LocalDate.of(2025, 3, 1));

        c1.agregarSintoma("Dolor de cabeza", 37.5f, 70f, 1.75f);
        c1.agregarSintoma("Fiebre", 38.2f, 70f, 1.75f);

        c1.agregarDiagnostico("Gripe");

        c1.getReceta().agregarMedicamento("Paracetamol");
        c1.getReceta().agregarRecomendacion("Reposo por 3 días");

        p.agregarConsulta(c1);

        p.mostrarDatos();
    }
}