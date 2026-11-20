import java.util.Scanner;

public class Ejercicio_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digita el precio unitario del producto y la cantadad de compra ");
        double precio = sc.nextDouble();
        double cantidad = sc.nextDouble();

        double subtotal = precio * cantidad;
        double IVA = subtotal * 0.19;
        double descuento = subtotal * 0.10;
        double total_Pago = subtotal + IVA - descuento;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Iva: " + IVA);
        System.out.println("Descuento: " + descuento);
        System.out.println("Pago Total: " + total_Pago);

        sc.close();
    }
}
