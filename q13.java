import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de linhas e colunas:");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matriz = new int[l][c];

        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        System.out.println("Digite o limite de intensidade k:");
        int k = teclado.nextInt();

        // Chamada das funções para processar os dados
        double media = calcularMedia(matriz, l, c);
        int maiorValor = encontrarMaior(matriz, l, c);
        int contagemAcimaK = contarAcimaK(matriz, l, c, k);

        System.out.println();
        System.out.printf("Media dos elementos: %.2f\n", media);
        System.out.println("Maior elemento: " + maiorValor);
        System.out.println("Quantidade acima de " + k + ": " + contagemAcimaK);

        teclado.close();
    }

    // Função para calcular a média de todos os elementos da matriz
    public static double calcularMedia(int[][] matriz, int l, int c) {
        double soma = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                soma += matriz[i][j];
            }
        }
        return soma / (l * c);
    }

    // Função para encontrar o maior valor na matriz
    public static int encontrarMaior(int[][] matriz, int l, int c) {
        int maior = matriz[0][0];
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                }
            }
        }
        return maior;
    }

    // Função para contar quantos elementos são estritamente maiores que k
    public static int contarAcimaK(int[][] matriz, int l, int c, int k) {
        int cont = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (matriz[i][j] > k) {
                    cont++;
                }
            }
        }
        return cont;
    }
}