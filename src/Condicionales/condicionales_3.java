import java.util.Scanner;
public class condicionales_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        System.out.println("Digita la opcion ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Digita el valor");
                double metros = sc.nextDouble();
                double centimetros = metros * 100;
                System.out.println("El resultado en centimetros " + centimetros);
                break;
            case 2:
                System.out.println("Digita el valor");
                double kilogramos = sc.nextDouble();
                double gramos = kilogramos * 1000;
                System.out.println("El valor en gramos es " + gramos );
                break;
            case 3:
                System.out.println("Digita el valor");
                double litros = sc.nextDouble();
                double mililitros = litros * 1000;
                System.out.println("El valor en mililitros es " + mililitros);
                break;
            case 4:
                System.out.println("Saliendo... "); 
                break;
        }
        System.out.println("Gracias, Byeee ");
sc.close();
    }
}
