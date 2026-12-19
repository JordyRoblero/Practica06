package model;

public class Estudiante {

    private int numero;
    private double[] notas = new double[10];
    private double promedio;
    private String estado;

    public Estudiante(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int posicion, double nota) {
        notas[posicion] = nota;
    }

    public void calcularPromedio() {

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        promedio = suma;
    }

    public void calcularEstado() {

        if (promedio >= 70) {
            estado = "APROBADO";
        } else if (promedio >= 65) {
            estado = "SUSPENSO";
        } else {
            estado = "REPROBADO";
        }
    }

    public double getPromedio() {
        return promedio;
    }

    public String getEstado() {
        return estado;
    }
}