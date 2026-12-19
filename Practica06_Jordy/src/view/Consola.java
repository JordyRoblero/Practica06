package view;

import model.Docente;
import model.Estudiante;

public class Consola {

    public void mostrarInicio() {

        System.out.println("\n========================================");
        System.out.println("       SISTEMA DE CALIFICACIONES");
        System.out.println("========================================");
        System.out.println("Iniciando 5 docentes mediante hilos...");
    }

    public void mostrarDocente(Docente docente) {

        System.out.println("\n========================================");
        System.out.println("             DOCENTE " + docente.getNumero());
        System.out.println("========================================");

        System.out.printf("%-15s %-12s %-15s\n",
                "ESTUDIANTE", "PROMEDIO", "ESTADO");

        for (Estudiante e : docente.getEstudiantes()) {

            System.out.printf("%-15s %-12.2f %-15s\n",
                    "Estudiante " + e.getNumero(),
                    e.getPromedio(),
                    e.getEstado());

            System.out.print("Notas: ");

            for (double nota : e.getNotas()) {
                System.out.printf("%.1f ", nota);
            }

            System.out.println();
        }

        System.out.println("\nRESUMEN DOCENTE " + docente.getNumero());

        System.out.println("Aprobados: " + docente.getAprobados());
        System.out.println("Suspensos: " + docente.getSuspensos());
        System.out.println("Reprobados: " + docente.getReprobados());

        int total = docente.getEstudiantes().size();

        System.out.printf("Porcentaje aprobados: %.2f%%\n",
                docente.getAprobados() * 100.0 / total);

        System.out.printf("Porcentaje suspensos: %.2f%%\n",
                docente.getSuspensos() * 100.0 / total);

        System.out.printf("Porcentaje reprobados: %.2f%%\n",
                docente.getReprobados() * 100.0 / total);
    }

    public void mostrarGeneral(int aprobados, int suspensos,
            int reprobados, double promedio) {

        int total = 30;

        System.out.println("\n========================================");
        System.out.println("          RESULTADOS GENERALES");
        System.out.println("========================================");

        System.out.println("Total estudiantes: " + total);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Suspensos: " + suspensos);
        System.out.println("Reprobados: " + reprobados);

        System.out.printf("Promedio general: %.2f\n", promedio / total);

        System.out.printf("Porcentaje aprobados: %.2f%%\n",
                aprobados * 100.0 / total);

        System.out.printf("Porcentaje suspensos: %.2f%%\n",
                suspensos * 100.0 / total);

        System.out.printf("Porcentaje reprobados: %.2f%%\n",
                reprobados * 100.0 / total);

        System.out.println("\nTODOS LOS HILOS HAN FINALIZADO");
        System.out.println("========================================");
    }
}