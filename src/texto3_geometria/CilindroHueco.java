package texto3_geometria;

import java.util.Scanner;

public class CilindroHueco extends CilindroGeom {
    private double radioInterno;

    public void leerRadioInterno(Scanner scanner) {
        System.out.print("Ingrese el radio interno: ");
        this.radioInterno = scanner.nextDouble();
    }

    @Override
    public double area() {
        double areaBases = 2 * Math.PI * (Math.pow(radio, 2) - Math.pow(radioInterno, 2));
        double areaLateralExterna = 2 * Math.PI * radio * altura;
        double areaLateralInterna = 2 * Math.PI * radioInterno * altura;
        return areaBases + areaLateralExterna + areaLateralInterna;
    }

    @Override
    public double volumen() {
        return Math.PI * (Math.pow(radio, 2) - Math.pow(radioInterno, 2)) * altura;
    }
}