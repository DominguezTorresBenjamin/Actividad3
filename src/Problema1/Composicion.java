package Problema1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Composicion {

    private String titulo;
    private String duracion;
    private String genero;
    private LocalDate fechaRegistro;
    private LocalDate fechaEstreno;

    // Relación de composición (0..*)
    private List<Solicitud> listaDeSolicitudes;

    public Composicion(String titulo, String duracion, String genero, LocalDate fechaRegistro) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.listaDeSolicitudes = new ArrayList<>();
    }

    public void agregarSolicitud(Solicitud solicitud) {
        listaDeSolicitudes.add(solicitud);
    }

    public List<String> obtenerListaInterpretes() {
        List<String> interpretes = new ArrayList<>();

        for (Solicitud s : listaDeSolicitudes) {
            if (!interpretes.contains(s.getNombreInterprete())) {
                interpretes.add(s.getNombreInterprete());
            }
        }

        return interpretes;
    }

    public void modificarFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public void mostrarDatos() {
        System.out.println("Título: " + titulo);
        System.out.println("Duración: " + duracion);
        System.out.println("Género: " + genero);
        System.out.println("Fecha Registro: " + fechaRegistro);
        System.out.println("Fecha Estreno: " + fechaEstreno);

        System.out.println("\nIntérpretes:");
        for (String i : obtenerListaInterpretes()) {
            System.out.println("- " + i);
        }

        System.out.println("\nSolicitudes:");
        for (Solicitud s : listaDeSolicitudes) {
            System.out.println(s);
        }
    }
}