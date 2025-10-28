import java.util.Scanner;

public class soma {
    public static void main(String[] args) {
        // Declarações
        int[] vetor = new int[5];
        int soma = 0;
        Scanner scanner = new Scanner(System.in);

        // Processamento
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            vetor[i] = scanner.nextInt();
            soma += vetor[i];
        }

        // Saída
        System.out.println("A soma dos elementos do vetor é: " + soma);

        scanner.close();
    }
}
