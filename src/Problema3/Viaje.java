package Problema3;

import java.time.LocalDate;

public class Viaje {
    private String ciudad;
    private String destino;
    private String direccion;
    private LocalDate fechaViaje;
    private LocalDate fechaRegreso;
    private String descripcionDeLaCarga;
    private float montoDelViaje;

    public Viaje(String ciudad, String destino, String direccion,
                 LocalDate fechaViaje, LocalDate fechaRegreso,
                 String descripcionDeLaCarga, float montoDelViaje) {

        this.ciudad = ciudad;
        this.destino = destino;
        this.direccion = direccion;
        this.fechaViaje = fechaViaje;
        this.fechaRegreso = fechaRegreso;
        this.descripcionDeLaCarga = descripcionDeLaCarga;
        this.montoDelViaje = montoDelViaje;
    }

    public boolean validarFechas() {
        return !fechaRegreso.isBefore(fechaViaje);
    }

    @Override
    public String toString() {
        return ciudad + " -> " + destino +
                " | Dirección: " + direccion +
                " | Salida: " + fechaViaje +
                " | Regreso: " + fechaRegreso +
                " | Carga: " + descripcionDeLaCarga +
                " | Monto: $" + montoDelViaje;
    }
}