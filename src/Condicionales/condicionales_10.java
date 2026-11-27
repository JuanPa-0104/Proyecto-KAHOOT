import java.util.Scanner;
public class condicionales_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota;
        String calificacion;

        System.out.print("Ingrese una nota de 0.0 a 5.0: ");
        nota = sc.nextDouble();

        if (nota < 0 || nota > 5) {
            System.out.println("Nota no valida");
        } else if (nota >= 4.5) {
            calificacion = "Excelente";
            System.out.println(calificacion);
        } else if (nota >= 4.0) {
            calificacion = "Sobresaliente";
            System.out.println(calificacion);
        } else if (nota >= 3.5) {
            calificacion = "Aceptable";
            System.out.println(calificacion);
        } else if (nota >= 3.0) {
            calificacion = "Insuficiente";
            System.out.println(calificacion);
        } else {
            calificacion = "Deficiente";
            System.out.println(calificacion);
        }

        sc.close();

    }
}
