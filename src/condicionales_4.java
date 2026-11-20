import java.util.Scanner;
public class condicionales_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digita los valores ");
        int opcion = 0;

        System.out.println("1. Suma ");
        System.out.println("2. Resta ");
        System.out.println("3. Multiplicacion ");
        System.out.println("4. Division ");
        
        System.out.println("Digita los valores ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println("Elige la opcion ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Digita los valores ");
                System.out.println("La suma es " + (num1 + num2));
                break;
            case 2:
                System.out.println("Digita los valores ");
                System.out.println("La resta es " + (num1 - num2));
                break;
            case 3:
                System.out.println("Digita los valores ");
                System.out.println("La multiplicacion es " + (num1 * num2));
                break;
            case 4:
                System.out.println("Digita los valores ");
                System.out.println("La division es " + (num1 / num2));
                break;
        }
        sc.close();
    }
}
