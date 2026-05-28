package diagrama2_personas;

import java.util.Scanner;

public class MainDiagrama2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
        System.out.print("Nombre: ");
        String nombreEst = scanner.nextLine();
        System.out.print("Dirección: ");
        String dirEst = scanner.nextLine();
        System.out.print("Programa/Carrera: ");
        String programa = scanner.nextLine();
        System.out.print("Año: ");
        int anio = scanner.nextInt();
        System.out.print("Cuota (fee): ");
        double cuota = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer

        Student estudiante = new Student(nombreEst, dirEst, programa, anio, cuota);

        System.out.println("\n--- RESULTADO ESTUDIANTE ---");
        System.out.println(estudiante.toString());
    }
}