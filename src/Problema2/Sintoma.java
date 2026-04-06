package Problema2;

public class Sintoma {
    private String descripcion;
    private float temperatura;
    private float peso;
    private float altura;

    public Sintoma(String descripcion, float temperatura, float peso, float altura) {
        this.descripcion = descripcion;
        this.temperatura = temperatura;
        this.peso = peso;
        this.altura = altura;
    }

    @Override
    public String toString() {
        return descripcion + " | Temp: " + temperatura +
                " | Peso: " + peso + " | Altura: " + altura;
    }
}