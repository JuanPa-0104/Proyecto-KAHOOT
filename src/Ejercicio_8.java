import java.util.Scanner;

public class Ejercicio_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite los grados centigrados ");
        double Celsius = sc.nextDouble();
        double Fahrenheit = Celsius * 1.8 + 32;

        System.out.println("Fahrenheit: " + Fahrenheit);

        sc.close();

    }
}
