import java.util.Scanner;

public class CuadradosDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int n = sc.nextInt();

        int i = 1;
        do {
            System.out.println(i + "^2 = " + (i * i));
            i++;
        } while (i <= n);
    }
}
