
import java.util.Scanner;

public class condicionales_15 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int monto, billetes;

        System.out.print("Ingrese el monto a retirar: ");
        monto = sc.nextInt();

        if (monto <= 0 || monto % 10000 != 0) {

            System.out.println("Error: el monto debe ser positivo y multiplo de 10.000");

        } else {

            billetes = monto / 100000;
            monto = monto % 100000;
            System.out.println("Billetes de 100.000: " + billetes);

            billetes = monto / 50000;
            monto = monto % 50000;
            System.out.println("Billetes de 50.000: " + billetes);

            billetes = monto / 20000;
            monto = monto % 20000;
            System.out.println("Billetes de 20.000: " + billetes);

            billetes = monto / 10000;
            System.out.println("Billetes de 10.000: " + billetes);
        }

        sc.close();
    }
}

