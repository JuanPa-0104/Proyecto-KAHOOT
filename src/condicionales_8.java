import java.util.Scanner;
public class condicionales_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite la nota ");
        int nota = sc.nextInt();
        char calificacion;
        int decena;

        if (nota <= 100) {
            calificacion = 'A';
        } else if (nota <= 89) {
            calificacion = 'B';
        } else if (nota <= 79) {
            calificacion = 'C';
        } else if (nota <= 69) {
            calificacion = 'D';
        } else if (nota <= 59) {
            calificacion = 'F';
        } 

        System.out.print("Ingrese una nota de 0 a 100: ");
        nota = sc.nextInt();

        if (nota < 0 || nota > 100) {
            System.out.println("Nota no valida");
        } else {

            decena = nota / 10;

            switch (decena) {
                case 10:
                case 9:
                    calificacion = 'A';
                    break;

                case 8:
                    calificacion = 'B';
                    break;

                case 7:
                    calificacion = 'C';
                    break;

                case 6:
                    calificacion = 'D';
                    break;

                default:
                    calificacion = 'F';
                    break;
            }

            System.out.println("Calificacion: " + calificacion);
        
        }
        sc.close();
    }
}
