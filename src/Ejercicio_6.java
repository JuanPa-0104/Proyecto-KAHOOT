import java.util.Scanner;

public class Ejercicio_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out. println("Digite la altura medida de la base y la altura ");
        double base = sc.nextInt();
        double altura = sc.nextInt();

        double Area = base * altura;
        double Perimetro = 2 * (base + altura );

        System.out.println("Area: " + Area );
        System.out.println("Perimetro: " + Perimetro);

        sc.close();
    }

}
