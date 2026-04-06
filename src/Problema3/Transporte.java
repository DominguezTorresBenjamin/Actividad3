package Problema3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Transporte {

    private String marca;
    private String modelo;
    private float cantidadMaximaDeCarga;
    private LocalDate fechaDeAdquisicion;

    // Composición 0..*
    private List<Viaje> listaDeViajes;

    public Transporte(String marca, String modelo, float cantidadMaximaDeCarga, LocalDate fechaDeAdquisicion) {
        this.marca = marca;
        this.modelo = modelo;
        this.cantidadMaximaDeCarga = cantidadMaximaDeCarga;
        this.fechaDeAdquisicion = fechaDeAdquisicion;
        this.listaDeViajes = new ArrayList<>();
    }

    // Agregar viaje (validando fechas)
    public void agregarViaje(Viaje viaje) {
        if (viaje.validarFechas()) {
            listaDeViajes.add(viaje);
        } else {
            System.out.println("Error: fechas inválidas en el viaje.");
        }
    }

    // Eliminar viaje (cancelación)
    public void eliminarViaje(Viaje viaje) {
        listaDeViajes.remove(viaje);
    }

    public void mostrarViajes() {
        System.out.println("Transporte: " + marca + " " + modelo);
        System.out.println("Capacidad: " + cantidadMaximaDeCarga + " toneladas");
        System.out.println("Fecha adquisición: " + fechaDeAdquisicion);

        System.out.println("\nViajes:");
        for (Viaje v : listaDeViajes) {
            System.out.println("------------------");
            System.out.println(v);
        }
    }
}