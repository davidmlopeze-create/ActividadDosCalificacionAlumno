import java.util.Scanner;

public class CalificacionAlumno {

    // Atributos de la clase
    private String nombre;
    private double[] calificaciones = new double[5];

    // Método 1: Calcula el promedio (Recibe el array y regresa un double)
    public double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    // Método 2: Obtiene la letra de la calificación (Recibe el promedio y regresa un char)
    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    // Método 3: Imprime los resultados con el formato exacto requerido
    public void imprimirResultados(String estudiante, double[] notas, double promedio, char letra) {
        System.out.println("Nombre del estudiante: " + estudiante);
        System.out.println("Calificación 1: " + notas[0]);
        System.out.println("Calificación 2: " + notas[1]);
        System.out.println("Calificación 3: " + notas[2]);
        System.out.println("Calificación 4: " + notas[3]);
        System.out.println("Calificación 5: " + notas[4]);
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + letra);
    }

    // Método Main para ejecutar y probar el programa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalificacionAlumno alumno = new CalificacionAlumno();

        // Captura de datos
        System.out.print("Ingresa el nombre del estudiante: ");
        alumno.nombre = scanner.nextLine();

        System.out.println("Ingresa las 5 calificaciones:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Materia " + (i + 1) + ": ");
            alumno.calificaciones[i] = scanner.nextDouble();
        }

        System.out.println("\n--- REPORTE DE RESULTADOS ---");

        // 1. Calcular promedio
        double prom = alumno.calcularPromedio(alumno.calificaciones);

        // 2. Obtener la letra
        char letraFinal = alumno.obtenerCalificacionFinal(prom);

        // 3. Imprimir todo con el formato solicitado
        alumno.imprimirResultados(alumno.nombre, alumno.calificaciones, prom, letraFinal);

        scanner.close();
    }
}
