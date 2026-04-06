package Problema2;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Paciente {
    private String nombre;
    private String rfc;
    private LocalDate fechaNacimiento;
    private List<Consulta> listaConsultas;

    public Paciente(String nombre, String rfc, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.fechaNacimiento = fechaNacimiento;
        this.listaConsultas = new ArrayList<>();
    }

    public void agregarConsulta(Consulta consulta) {
        listaConsultas.add(consulta);
    }

    public List<Consulta> obtenerListaConsultas() {
        return listaConsultas;
    }

    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public void mostrarDatos() {
        System.out.println("Paciente: " + nombre);
        System.out.println("RFC: " + rfc);
        System.out.println("Edad: " + calcularEdad());

        System.out.println("\nConsultas:");
        for (Consulta c : listaConsultas) {
            System.out.println("-------------------");
            System.out.println(c);
        }
    }
}