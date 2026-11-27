import java.util.Scanner;

public class Ejercicio_2 {
    public static void main(String[] args)  {
       Scanner sc = new Scanner(System.in);
       System.out.println("Digita los valores ");
       int num1 = sc.nextInt();
       int num2 = sc.nextInt();
// Declarar variables como primero 
       int suma = num1 + num2;
       int producto = num1 * num2;
       int diferencia = num1 - num2;
       int cosciente = num1 / num2;
// Escribir el resultado agragar (+) para unir texto
       System.out.println("Suma: " + suma );
       System.out.println("producto: " + producto );
       System.out.println("Diferencia: " + diferencia );
       System.out.println("Cosciente: " + cosciente );
    
       sc.close();
    }
}


