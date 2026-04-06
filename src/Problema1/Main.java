package Problema1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Composicion c = new Composicion(
                "Obra No.1",
                "3:45",
                "Clásica",
                LocalDate.of(2023, 5, 10)
        );

        c.modificarFechaEstreno(LocalDate.of(2024, 1, 20));

        Solicitud s1 = new Solicitud(
                "Luis",
                LocalDate.of(2024, 2, 1),
                LocalDate.of(2024, 2, 2),
                "Sony"
        );

        Solicitud s2 = new Solicitud(
                "Maria",
                LocalDate.of(2024, 3, 1),
                LocalDate.of(2024, 3, 3),
                "Universal"
        );

        c.agregarSolicitud(s1);
        c.agregarSolicitud(s2);

        c.mostrarDatos();
    }
}