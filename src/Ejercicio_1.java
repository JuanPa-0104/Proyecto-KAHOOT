import java.util.Scanner;
 // (Scanner) lee los datos del teclado
// (import java.util.*;) - Importa casi todo de "Util"
public class Ejercicio_1 {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite los numeros ");
        int numero1 = sc.nextInt();
        int numero2 = sc.nextInt();
        int numero3 = sc.nextInt();
        int numero4 = sc.nextInt();

        System.out.print(numero1 + " ");
        System.out.print(numero2 + " ");
        System.out.print(numero3 + " ");
        System.out.print(numero4 + " ");

        sc.close();
        
    }
}
