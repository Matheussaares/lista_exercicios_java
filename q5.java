import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de dias:");
        int n = teclado.nextInt();

        int[] producao = new int[n];

        System.out.println("Digite a producao diaria:");
        for(int i = 0; i < producao.length; i++) {
            producao[i] = teclado.nextInt();
        }

        // Chamada das funções para processar os dados
        int maiorProducao = encontrarMaior(producao);
        int menorProducao = encontrarMenor(producao);
        int maiorCrescimento = calcularMaiorCrescimento(producao);

        System.out.println();
        System.out.println("Maior producao: " + maiorProducao);
        System.out.println("Menor producao: " + menorProducao);
        System.out.println("Maior crescimento consecutivo: " + maiorCrescimento);

        teclado.close();
    }

    // Função para encontrar o maior valor do vetor
    public static int encontrarMaior(int[] vetor) {
        int maior = vetor[0];
        for (int valor : vetor) {
            if (valor > maior) maior = valor;
        }
        return maior;
    }

    // Função para encontrar o menor valor do vetor
    public static int encontrarMenor(int[] vetor) {
        int menor = vetor[0];
        for (int valor : vetor) {
            if (valor < menor) menor = valor;
        }
        return menor;
    }

    // Função para calcular o maior crescimento entre dias consecutivos
    public static int calcularMaiorCrescimento(int[] vetor) {
        int maiorCrescimento = 0;
        for (int i = 1; i < vetor.length; i++) {
            int diferenca = vetor[i] - vetor[i - 1];
            if (diferenca > maiorCrescimento) {
                maiorCrescimento = diferenca;
            }
        }
        return maiorCrescimento;
    }
}