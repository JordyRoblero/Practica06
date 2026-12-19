package controller;

import model.Docente;
import model.Estudiante;
import view.Consola;

public class ControladorP {

    private Consola Consola;

    public ControladorP() {
    	Consola = new Consola();
    }

    public void iniciar() {

        Docente[] docentes = new Docente[5];

        Consola.mostrarInicio();

        for (int i = 0; i < 5; i++) {

            docentes[i] = new Docente(i + 1);

            docentes[i].start();
        }
        try {

            for (int i = 0; i < 5; i++) {
                docentes[i].join();
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Ejecución interrumpida");
            return;
        }

        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;

        double sumaPromedios = 0;

        for (Docente docente : docentes) {

        	Consola.mostrarDocente(docente);

            aprobados += docente.getAprobados();
            suspensos += docente.getSuspensos();
            reprobados += docente.getReprobados();

            for (Estudiante estudiante : docente.getEstudiantes()) {
                sumaPromedios += estudiante.getPromedio();
            }
        }

        Consola.mostrarGeneral(
            aprobados,
            suspensos,
            reprobados,
            sumaPromedios
        );
    }
}