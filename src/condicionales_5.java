import java.util.Scanner;
public class condicionales_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digita el año ");
        int año = sc.nextInt();

        if (año <= 0 ) {
            System.out.println("El año debe ser mayor que cero ");
        } else if ((año / 400) * 400 == año) {
            System.out.println("Es año bisiesto ");
        } else if ((año / 100 ) * 100 == año) {
            System.out.println("No es año bisiesto ");
        } else if ((año / 4 ) * 4 == año) {
            System.out.println("Es año bisiesto ");
        } else {
            System.out.println("No es bisiesto ");
        }
        sc.close();
    }    
}
