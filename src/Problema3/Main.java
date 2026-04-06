package Problema3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Transporte t = new Transporte(
                "Volvo",
                "FH16",
                25.0f,
                LocalDate.of(2020, 5, 10)
        );

        Viaje v1 = new Viaje(
                "Orizaba",
                "CDMX",
                "Av. Reforma 123",
                LocalDate.of(2025, 4, 1),
                LocalDate.of(2025, 4, 2),
                "Electrodomésticos",
                15000f
        );

        Viaje v2 = new Viaje(
                "Puebla",
                "Veracruz",
                "Puerto 45",
                LocalDate.of(2025, 4, 5),
                LocalDate.of(2025, 4, 6),
                "Alimentos",
                12000f
        );

        t.agregarViaje(v1);
        t.agregarViaje(v2);

        // Cancelar un viaje
        t.eliminarViaje(v1);

        t.mostrarViajes();
    }
}