import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a ordem da matriz quadrada:");
        int n = teclado.nextInt();

        int[][] matriz = new int[n][n];

        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        // Chamada das funções de processamento
        boolean diagonalZeros = verificarDiagonalComZeros(matriz, n);
        processarMaiorForaDiagonal(matriz, n);
        int indiceLinhaMenor = encontrarLinhaMenorSoma(matriz, n);

        System.out.println();
        System.out.println("Diagonal principal com zeros: " + (diagonalZeros ? "sim" : "nao"));
        // O print do maior valor fora da diagonal está dentro da função processarMaiorForaDiagonal
        System.out.println("Linha com menor soma: " + indiceLinhaMenor);

        teclado.close();
    }

    // Função para verificar se a diagonal principal contém apenas zeros
    public static boolean verificarDiagonalComZeros(int[][] matriz, int n) {
        for (int i = 0; i < n; i++) {
            if (matriz[i][i] != 0) {
                return false;
            }
        }
        return true;
    }

    // Função para encontrar o maior valor fora da diagonal e imprimir sua posição
    public static void processarMaiorForaDiagonal(int[][] matriz, int n) {
        int maior = -1;
        int linhaM = 0;
        int colunaM = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    if (maior == -1 || matriz[i][j] > maior) {
                        maior = matriz[i][j];
                        linhaM = i;
                        colunaM = j;
                    }
                }
            }
        }
        System.out.println("Maior valor fora da diagonal: " + maior + " (" + linhaM + "," + colunaM + ")");
    }

    // Função para identificar a linha com a menor soma total
    public static int encontrarLinhaMenorSoma(int[][] matriz, int n) {
        int menorSoma = 0;
        int indiceMenor = 0;

        for (int i = 0; i < n; i++) {
            int somaAtual = 0;
            for (int j = 0; j < n; j++) {
                somaAtual += matriz[i][j];
            }

            if (i == 0 || somaAtual < menorSoma) {
                menorSoma = somaAtual;
                indiceMenor = i;
            }
        }
        return indiceMenor;
    }
}