import java.util.Scanner;
public class condicionales_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor_descuento;
        double valor_total;

        System.out.println("Digita el precio del producto ");
        int valor = sc.nextInt();

        if (valor < 50000) {
            System.out.println("No obtiene descuento ");
        } else if (valor <= 100000) {
        valor_descuento = valor * 0.05;
        valor_total = valor - valor_descuento; 
        System.out.println("El valor total con el descuento es: " + valor_total);
        } else if (valor <= 200000) {
        valor_descuento = valor * 0.10;
        valor_total = valor - valor_descuento;
        System.out.println("El valor total con su descuento es: " + valor_total);
        } else if (valor > 200000) {
        valor_descuento = valor * 0.15;
        valor_total = valor - valor_descuento;
        System.out.println("El valor total con el descuento de 15% es de: " + valor_total);
        }
        System.out.println("Gracia por su compra!!! ");
        
    sc.close();
    }
}
