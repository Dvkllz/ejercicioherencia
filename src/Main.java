import java.util.Scanner;

// Importamos todas nuestras clases principales de cada paquete
import diagrama1_circulo.MainDiagrama1;
import diagrama2_personas.MainDiagrama2;
import diagrama3_figuras.MainDiagrama3;
import diagrama4_animales.MainDiagrama4;
import texto1_editorial.MainTexto1;
import texto2_registro.MainTexto2;
import texto3_geometria.MainTexto3;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("      PROYECTO HERENCIA Y POLIMORFISMO");
            System.out.println("========================================");
            System.out.println("1. Diagrama 1: Círculo y Cilindro");
            System.out.println("2. Diagrama 2: Estudiantes y Personal");
            System.out.println("3. Diagrama 3: Figuras Geométricas");
            System.out.println("4. Diagrama 4: Animales (Gato y Perro)");
            System.out.println("5. Ejercicio Texto 1: Editorial");
            System.out.println("6. Ejercicio Texto 2: Registro Dirección");
            System.out.println("7. Ejercicio Texto 3: Geometría Fórmulas");
            System.out.println("8. EJECUTAR TODOS SEGUIDOS");
            System.out.println("0. Salir del programa");
            System.out.print("\nElige una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    MainDiagrama1.main(null);
                    break;
                case 2:
                    MainDiagrama2.main(null);
                    break;
                case 3:
                    MainDiagrama3.main(null);
                    break;
                case 4:
                    MainDiagrama4.main(null);
                    break;
                case 5:
                    MainTexto1.main(null);
                    break;
                case 6:
                    MainTexto2.main(null);
                    break;
                case 7:
                    MainTexto3.main(null);
                    break;
                case 8:
                    System.out.println("\n--- EJECUTANDO TODO EL PROYECTO ---");
                    MainDiagrama1.main(null);
                    MainDiagrama2.main(null);
                    MainDiagrama3.main(null);
                    MainDiagrama4.main(null);
                    MainTexto1.main(null);
                    MainTexto2.main(null);
                    MainTexto3.main(null);
                    break;
                case 0:
                    System.out.println("¡Saliendo! Éxitos con la entrega.");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}