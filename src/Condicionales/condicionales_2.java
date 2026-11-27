import java.util.Scanner;
public class condicionales_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite los lados del triangulo ");
        double lado1 = sc.nextInt();
        double lado2 = sc.nextInt();
        double lado3 = sc.nextInt();

        if (lado1 < 0 || lado2 < 0 || lado3 < 0 ) {
            System.out.println("Los valores deben ser mayores a cero ");
        } else if (lado1 + lado2 <= lado3
            || lado1 +lado3 <= lado2
            || lado2 + lado3 <= lado1) {
            System.out.println("No forman un triangulo ");
        } else if (lado1 == lado2 && lado2 == lado3 ) {
            System.out.println("Es un triangulo equilatero ");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("Es un triangulo Isosceles ");
        } else {
            System.out.println("Es un escaleno ");
        }
        sc.close();
    
    }
}
