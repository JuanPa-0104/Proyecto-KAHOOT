
import java.util.Scanner;

public class condicionales_13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String usuario, contrasena;

        System.out.print("Ingrese su usuario: ");
        usuario = sc.nextLine();
        System.out.print("Ingrese su contrasena: ");
        contrasena = sc.nextLine();

        switch (usuario) {

            case "admin":
                if (contrasena.equals("1234")) {
                    System.out.println("Acceso total");
                } else {
                    System.out.println("Contrasena incorrecta");
                }
                break;
            case "invitado":
                if (contrasena.equals("0000")) {
                    System.out.println("Acceso limitado");
                } else {
                    System.out.println("Contrasena incorrecta");
                }
                break;
            default:
                System.out.println("Usuario no reconocido");
                break;
        }

        sc.close();
    }
}
