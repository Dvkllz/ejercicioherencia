package texto1_editorial;

import java.util.Scanner;

public class MainTexto1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- DATOS DEL LIBRO ---");
        System.out.print("Título del libro: ");
        String tituloLibro = scanner.nextLine();
        System.out.print("Precio del libro: ");
        float precioLibro = scanner.nextFloat();
        System.out.print("Número de páginas: ");
        int paginas = scanner.nextInt();
        System.out.print("Año de publicación: ");
        int anio = scanner.nextInt();
        scanner.nextLine();

        Libro libro = new Libro(tituloLibro, precioLibro, paginas, anio);

        System.out.println("\n--- DATOS DEL DISCO ---");
        System.out.print("Título del disco: ");
        String tituloDisco = scanner.nextLine();
        System.out.print("Precio del disco (entero): ");
        int precioDisco = scanner.nextInt();
        System.out.print("Duración en minutos: ");
        float duracion = scanner.nextFloat();
        scanner.nextLine();

        Disco disco = new Disco(tituloDisco, precioDisco, duracion);

        System.out.println("\n--- RESULTADOS EDITORIAL ---");
        libro.mostrar();
        disco.mostrar();
    }
}