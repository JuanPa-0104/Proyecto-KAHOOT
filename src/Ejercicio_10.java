import java.util.Scanner;

public class Ejercicio_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digita el radio y la altura del cilindro ");
        double radio = sc.nextDouble();
        double altura = sc.nextDouble();

        double area_Base = Math.PI * Math.pow(radio, altura);
        double area_Lateral = 2 * Math.PI * radio * altura;
        double area_Total = (2 * area_Base) * area_Lateral;
        double volumen =  area_Base * altura;

        System.out.println("Area Base: " + area_Base);
        System.out.println("Area Lateral: " + area_Lateral);
        System.out.println("Area Total: " + area_Total);
        System.out.println("Volumen: " + volumen);

        sc.close();


    }
}
