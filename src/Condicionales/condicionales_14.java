
import java.util.Scanner;

public class condicionales_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, estatura, imc;
        String clasificacion;

        System.out.print("Ingrese su peso en kg: ");
        peso = sc.nextDouble();
        System.out.print("Ingrese su estatura en metros: ");
        estatura = sc.nextDouble();

        if (peso <= 0 || estatura <= 0) {
            System.out.println("Datos no validos");
        } else {
            imc = peso / (estatura * estatura);
            if (imc < 18.5) {
                clasificacion = "Bajo peso";
            } else if (imc < 25) {
                clasificacion = "Normal";
            } else if (imc < 30) {
                clasificacion = "Sobrepeso";
            } else {
                clasificacion = "Obesidad";
            }
            System.out.printf("IMC: %.2f%n", imc);
            System.out.println("Clasificacion: " + clasificacion);
        }

        sc.close();
    }
}

