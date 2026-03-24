import java.util.Scanner;

public class VocalesConsonantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;

        do {
            System.out.print("Ingrese una letra (espacio para salir): ");
            letra = sc.next().charAt(0);

            if (letra == ' ') break;

            if ("aeiouAEIOU".indexOf(letra) != -1) {
                System.out.println("Es una vocal.");
            } else {
                System.out.println("Es una consonante.");
            }
        } while (letra != ' ');
    }
}
