import java.util.Scanner;

public class invertervetor {
    public static void main(String[] args) {
        // Declarações
        final int TAMANHO = 6;
        char[] vetorOriginal = new char[TAMANHO];
        char[] vetorInvertido = new char[TAMANHO];
        Scanner scanner = new Scanner(System.in);

        // Entrada de Dados
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print("Digite a " + (i + 1) + "ª letra: ");
            // lê apenas o primeiro caractere digitado
            vetorOriginal[i] = scanner.next().charAt(0);
        }

        // Processamento (Inversão)
        int j = TAMANHO - 1; // começa do final (índice 5 se TAMANHO = 6)
        for (int i = 0; i < TAMANHO; i++) {
            vetorInvertido[j] = vetorOriginal[i];
            j--;
        }

        // Saída
        System.out.print("\nVetor Original: ");
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print(vetorOriginal[i] + " ");
        }

        System.out.print("\nVetor Invertido: ");
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print(vetorInvertido[i] + " ");
        }

        System.out.println(); // pula linha final
        scanner.close();
    }
}
