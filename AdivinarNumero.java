import java.util.Scanner;

public class AdivinarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroSecreto = (int)(Math.random() * 100) + 1;
        int intento;

        do {
            System.out.print("Adivine el número (1-100): ");
            intento = sc.nextInt();
            if (intento > numeroSecreto) {
                System.out.println("Demasiado alto.");
            } else if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo.");
            }
        } while (intento != numeroSecreto);

        System.out.println("¡Correcto! El número era " + numeroSecreto);
    }
}
