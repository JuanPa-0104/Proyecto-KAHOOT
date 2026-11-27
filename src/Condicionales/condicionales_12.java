
import java.util.Scanner;

public class condicionales_12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;
        double radio, base, altura, lado, resultado;
        System.out.println("MENU DE FIGURAS GEOMETRICAS");
        System.out.println("1. Area de circulo");
        System.out.println("2. Area de triangulo");
        System.out.println("3. Area de rectangulo");
        System.out.println("4. Perimetro de cuadrado");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el radio: ");
                radio = sc.nextDouble();
                resultado = Math.PI * radio * radio;
                System.out.println("Area del circulo: " + resultado);
                break;
            case 2:
                System.out.print("Ingrese la base: ");
                base = sc.nextDouble();
                System.out.print("Ingrese la altura: ");
                altura = sc.nextDouble();
                resultado = (base * altura) / 2;
                System.out.println("Area del triangulo: " + resultado);
                break;
            case 3:
                System.out.print("Ingrese la base: ");
                base = sc.nextDouble();
                System.out.print("Ingrese la altura: ");
                altura = sc.nextDouble();
                resultado = base * altura;
                System.out.println("Area del rectangulo: " + resultado);
                break;
            case 4:
                System.out.print("Ingrese el lado: ");
                lado = sc.nextDouble();
                resultado = 4 * lado;
                System.out.println("Perimetro del cuadrado: " + resultado);
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
        sc.close();
    }
}

