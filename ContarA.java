import java.util.Scanner;

public class ContarA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine().toLowerCase();

        int contador = 0;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == 'a') contador++;
        }

        System.out.println("La letra 'a' aparece " + contador + " veces.");
    }
}
