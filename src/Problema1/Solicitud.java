package Problema1;

import java.time.LocalDate;

public class Solicitud {
    private String nombreInterprete;
    private LocalDate fechaSolicitud;
    private LocalDate fechaAutorizacion;
    private String compania;

    public Solicitud(String nombreInterprete, LocalDate fechaSolicitud, LocalDate fechaAutorizacion, String compania) {
        this.nombreInterprete = nombreInterprete;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaAutorizacion = fechaAutorizacion;
        this.compania = compania;
    }

    public String getNombreInterprete() {
        return nombreInterprete;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public LocalDate getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public String getCompania() {
        return compania;
    }

    @Override
    public String toString() {
        return nombreInterprete + " | " + fechaSolicitud + " | " + fechaAutorizacion + " | " + compania;
    }
}