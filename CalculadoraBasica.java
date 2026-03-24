import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        do {
            System.out.println("Seleccione operación:");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            int opcion = sc.nextInt();

            System.out.print("Ingrese primer número: ");
            double a = sc.nextDouble();
            System.out.print("Ingrese segundo número: ");
            double b = sc.nextDouble();

            switch (opcion) {
                case 1: System.out.println("Resultado: " + (a + b)); break;
                case 2: System.out.println("Resultado: " + (a - b)); break;
                case 3: System.out.println("Resultado: " + (a * b)); break;
                case 4: 
                    if (b != 0) System.out.println("Resultado: " + (a / b));
                    else System.out.println("Error: División entre cero.");
                    break;
                default: System.out.println("Opción inválida.");
            }

            System.out.print("¿Desea continuar? (s/n): ");
            continuar = sc.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');
    }
}
