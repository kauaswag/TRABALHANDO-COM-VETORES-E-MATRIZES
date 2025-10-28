import java.util.Scanner;

public class imparesepares {
    public static void main(String[] args) {
        // Declarações
        final int TAMANHO = 8;
        int[] vetorOriginal = new int[TAMANHO];
        int[] vetorPares = new int[TAMANHO]; // mesmo tamanho por simplicidade
        int[] vetorImpares = new int[TAMANHO]; // mesmo tamanho por simplicidade
        int contPares = 0;
        int contImpares = 0;

        Scanner scanner = new Scanner(System.in);

        // Entrada de Dados e separação
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            vetorOriginal[i] = scanner.nextInt();

            if (vetorOriginal[i] % 2 == 0) {
                vetorPares[contPares] = vetorOriginal[i];
                contPares++;
            } else {
                vetorImpares[contImpares] = vetorOriginal[i];
                contImpares++;
            }
        }

        // Saída
        System.out.println("\n=== Resultados ===");
        System.out.print("Números pares: ");
        for (int i = 0; i < contPares; i++) {
            System.out.print(vetorPares[i] + " ");
        }

        System.out.print("\nNúmeros ímpares: ");
        for (int i = 0; i < contImpares; i++) {
            System.out.print(vetorImpares[i] + " ");
        }

        System.out.println();
        scanner.close();
    }
}
