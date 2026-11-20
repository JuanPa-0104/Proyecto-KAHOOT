import java.util.Scanner;
public class condicionales_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite su edad ");
        int edad = sc.nextInt();

        if (edad <= 0) {
            System.out.println("Edad novalida ");
        } else if (edad <= 12) {
            System.out.println("Eres un niño ");
        } else if (edad <= 17) {
            System.out.println("Eres un adolescente ");
        } else if (edad <= 64 ) {
            System.out.println("Eres un adulto mayor ");
        } else if (edad >= 65 ) {
            System.out.println("Eres un adulto mayor ");
        }

        System.out.println("Segunda forma con switch ");

                if (edad < 0) {
            System.out.println("Edad no valida");
        } else {
            switch (edad / 10) {
                case 0:
                    System.out.println("Eres un niño");
                    break;
                case 1:
                    if (edad <= 12) {
                        System.out.println("Eres un niño");
                    } else if (edad <= 17) {
                        System.out.println("Eres un adolescente");
                    } else {
                        System.out.println("Eres un adulto");
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    System.out.println("Eres un adulto");
                    break;
                case 6:
                    if (edad <= 64) {
                        System.out.println("Eres un adulto");
                    } else {
                        System.out.println("Eres un adulto mayor");
                    }
                    break;
                default:
                    System.out.println("Eres un adulto mayor");
            }
        }
    sc.close();
    }
}
