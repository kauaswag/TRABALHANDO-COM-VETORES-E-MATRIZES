import java.util.Scanner;

public class Produtoescalar {
    public static void main(String[] args) {
        // Declarações
        final int TAMANHO = 4;
        int[] vetorA = new int[TAMANHO];
        int[] vetorB = new int[TAMANHO];
        int produtoEscalar = 0;

        Scanner scanner = new Scanner(System.in);

        // Entrada de Dados
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print("Digite o " + (i + 1) + "º número para o Vetor A: ");
            vetorA[i] = scanner.nextInt();

            System.out.print("Digite o " + (i + 1) + "º número para o Vetor B: ");
            vetorB[i] = scanner.nextInt();
        }

        // Processamento
        for (int i = 0; i < TAMANHO; i++) {
            produtoEscalar += vetorA[i] * vetorB[i];
        }

        // Saída
        System.out.println("\nO produto escalar entre os vetores é: " + produtoEscalar);

        scanner.close();
    }
}
