package diagrama1_circulo;

import java.util.Scanner;

public class MainDiagrama1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- CREANDO UN CILINDRO ---");
        System.out.print("Ingresa el radio: ");
        double radio = scanner.nextDouble();
        System.out.print("Ingresa la altura: ");
        double altura = scanner.nextDouble();

        Cylinder cilindro = new Cylinder(radio, altura);

        System.out.println("\n--- RESULTADO ---");
        System.out.println(cilindro.toString());
        System.out.println("Área de la base: " + cilindro.getArea());
        System.out.println("Volumen: " + cilindro.getVolume());
    }
}