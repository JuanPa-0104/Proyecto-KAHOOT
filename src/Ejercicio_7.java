import java.util.Scanner;

public class Ejercicio_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite las notas obtenidas ");
        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double nota3 = sc.nextDouble();

        double promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("Promedio: " + promedio);

        sc.close();

    }
}