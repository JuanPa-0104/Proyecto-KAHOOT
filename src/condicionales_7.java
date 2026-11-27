import java.util.Scanner;
public class condicionales_7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double salarioHora, horasTrabajadas, salarioTotal;
        double horasExtra, pagoNormal, pagoExtra;

        System.out.print("Ingrese el salario por hora: ");
        salarioHora = entrada.nextDouble();

        System.out.print("Ingrese las horas trabajadas: ");
        horasTrabajadas = entrada.nextDouble();

        if (horasTrabajadas > 40) {

            horasExtra = horasTrabajadas - 40;
            pagoNormal = 40 * salarioHora;
            pagoExtra = horasExtra * salarioHora * 1.5;

            salarioTotal = pagoNormal + pagoExtra;

        } else {

            salarioTotal = horasTrabajadas * salarioHora;

        }

        System.out.println("El salario total es: $" + salarioTotal);

        entrada.close();
    }
}

