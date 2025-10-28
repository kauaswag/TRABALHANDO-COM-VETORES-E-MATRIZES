import java.util.Scanner;

public class maiorelemento {
    public static void main(String[] args) {
        // Declarações
        double[] vetor = new double[10];
        double maior;
        int posicaoMaior;
        Scanner scanner = new Scanner(System.in);

        // Entrada de Dados
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número real: ");
            vetor[i] = scanner.nextDouble();
        }

        // Processamento
        maior = vetor[0];
        posicaoMaior = 0;

        for (int i = 1; i < 10; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
                posicaoMaior = i;
            }
        }

        // Saída
        System.out.println("O maior elemento é: " + maior);
        System.out.println("Ele está na posição (índice): " + (posicaoMaior + 1));

        scanner.close();
    }
}
