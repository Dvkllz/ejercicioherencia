package diagrama3_figuras;

import java.util.Scanner;

public class MainDiagrama3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- CREANDO UN CUADRADO ---");
        System.out.print("Ingresa la medida del lado: ");
        double lado = scanner.nextDouble();
        System.out.print("¿Está relleno? (escribe true o false): ");
        boolean relleno = scanner.nextBoolean();

        Square cuadrado = new Square(lado, relleno);

        System.out.println("\n--- RESULTADO FIGURA ---");
        System.out.println(cuadrado.toString());
        System.out.println("Área: " + cuadrado.getArea());
        System.out.println("Perímetro: " + cuadrado.getPerimeter());
    }
}