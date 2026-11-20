import java.util.Scanner;

public class condicionales_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double km, tarifa, total;
        int hora;
        boolean nocturno = false;

        System.out.print("Ingrese los kilometros recorridos: ");
        km = sc.nextDouble();

        System.out.print("Ingrese la hora del servicio (0-23): ");
        hora = sc.nextInt();

        if (km < 0 || hora < 0 || hora > 23) {
            System.out.println("Datos no validos");
        } else {

            if (km <= 5) {
                tarifa = km * 1200 + 3500;
            } else {
                tarifa = (5 * 1200) + ((km - 5) * 900) + 3500;
            }

            switch (hora) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 23:
                    nocturno = true;
                    break;

                default:
                    nocturno = false;
                    break;
            }

            if (nocturno) {
                total = tarifa * 1.20;
            } else {
                total = tarifa;
            }

            System.out.println("Total a pagar: $" + total);
        }

        sc.close();
    }

    }
