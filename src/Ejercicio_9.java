import java.util.Scanner;

public class Ejercicio_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sus horas trabajadar en su semana y el pago por hora laboral ");
        Double horas_Laborales = sc.nextDouble();
        Double pago_Hora = sc.nextDouble();

        Double salario_Bruto = horas_Laborales * pago_Hora;
        Double descuento = salario_Bruto * 0.05;
        Double salario_neto =  salario_Bruto - descuento;

        System.out.println("Salario Bruto: " + salario_Bruto);
        System.out.println("Descuento: " + descuento);
        System.out.println("Salario Neto:" + salario_neto);

        sc.close();
    }
}
