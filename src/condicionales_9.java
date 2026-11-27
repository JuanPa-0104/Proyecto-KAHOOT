import java.util.Scanner;
public class condicionales_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite el numero ");
        int numero = sc.nextInt();

        if (numero %2 == 0) {
            if (numero > 0) {
                System.out.println("El numero es par y positivo ");
            } else {
                System.out.println("El numero es impar y negativo ");
            }
            sc.close();
        }
    }
}
