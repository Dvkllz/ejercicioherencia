package texto3_geometria;

import java.util.Scanner;

public class MainTexto3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- DATOS DEL CÍRCULO ---");
        CirculoGeom circulo = new CirculoGeom();
        circulo.leerRadio(scanner);
        System.out.println("Circunferencia: " + circulo.circunferencia());
        System.out.println("Área: " + circulo.area());

        System.out.println("\n--- DATOS DEL CILINDRO ---");
        CilindroGeom cilindro = new CilindroGeom();
        cilindro.leerRadio(scanner);
        cilindro.leerAltura(scanner);
        System.out.println("Área: " + cilindro.area());
        System.out.println("Volumen: " + cilindro.volumen());

        System.out.println("\n--- DATOS DEL CILINDRO HUECO ---");
        CilindroHueco hueco = new CilindroHueco();
        hueco.leerRadio(scanner);
        hueco.leerRadioInterno(scanner);
        hueco.leerAltura(scanner);
        System.out.println("Área: " + hueco.area());
        System.out.println("Volumen: " + hueco.volumen());

        scanner.nextLine();
    }
}