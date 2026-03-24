import java.util.Scanner;

public class ConteoNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números desea ingresar?: ");
        int cantidad = sc.nextInt();

        int mayores = 0, menores = 0, iguales = 0;

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese un número: ");
            int num = sc.nextInt();
            if (num > 0) mayores++;
            else if (num < 0) menores++;
            else iguales++;
        }

        System.out.println("Mayores que 0: " + mayores);
        System.out.println("Menores que 0: " + menores);
        System.out.println("Iguales a 0: " + iguales);
    }
}
