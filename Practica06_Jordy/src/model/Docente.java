package model;

import java.util.ArrayList;
import java.util.Random;

public class Docente extends Thread {

    private int numero;
    private ArrayList<Estudiante> estudiantes;
    private Random random = new Random();

    private int aprobados = 0;
    private int suspensos = 0;
    private int reprobados = 0;

    public Docente(int numero) {

        this.numero = numero;
        estudiantes = new ArrayList<>();

        for (int i = 1; i <= 6; i++) {
            estudiantes.add(
                new Estudiante((numero - 1) * 6 + i)
            );
        }
    }

    @Override
    public void run() {

        for (Estudiante e : estudiantes) {

            double suma = 0;

            for (int i = 0; i < 10; i++) {

                double nota;

                do {
                    nota = random.nextInt(101) / 10.0;
                } while (nota <= 2);

                e.setNota(i, nota);
                suma += nota;
            }

            e.calcularPromedio();
            e.calcularEstado();

            switch (e.getEstado()) {

                case "APROBADO":
                    aprobados++;
                    break;

                case "SUSPENSO":
                    suspensos++;
                    break;

                case "REPROBADO":
                    reprobados++;
                    break;
            }
        }
    }

    public int getNumero() {
        return numero;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public int getAprobados() {
        return aprobados;
    }

    public int getSuspensos() {
        return suspensos;
    }

    public int getReprobados() {
        return reprobados;
    }
}