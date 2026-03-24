import java.util.Scanner;

public class ContadorDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();

        int digitos = String.valueOf(Math.abs(numero)).length();
        System.out.println("El número tiene " + digitos + " dígitos.");
    }
}
