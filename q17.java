import java.util.Scanner;

public class q17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de agencias (linhas) e dias (colunas):");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matriz = new int[l][c];

        System.out.println("Digite os valores movimentados:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        // Processamento das Linhas
        int[] resultadoLinha = encontrarMaiorSomaContiguaLinhas(matriz, l, c);
        
        // Processamento das Colunas
        int[] resultadoColuna = encontrarMaiorSomaContiguaColunas(matriz, l, c);

        System.out.println();
        System.out.println("Maior soma contigua em linha: " + resultadoLinha[0]);
        System.out.println("Linha da maior soma contigua: " + resultadoLinha[1]);
        System.out.println("Maior soma contigua em coluna: " + resultadoColuna[0]);
        System.out.println("Coluna da maior soma contigua: " + resultadoColuna[1]);

        teclado.close();
    }

    // Função para encontrar a maior soma contígua percorrendo as linhas
    public static int[] encontrarMaiorSomaContiguaLinhas(int[][] matriz, int l, int c) {
        int maiorGlobal = -2147483648; // Equivalente ao Integer.MIN_VALUE
        int indiceMaior = 0;

        for (int i = 0; i < l; i++) {
            int maiorLocal = matriz[i][0];
            int somaAtual = matriz[i][0];

            for (int j = 1; j < c; j++) {
                // Lógica manual para Math.max(matriz[i][j], somaAtual + matriz[i][j])
                int somaComAnterior = somaAtual + matriz[i][j];
                if (matriz[i][j] > somaComAnterior) {
                    somaAtual = matriz[i][j];
                } else {
                    somaAtual = somaComAnterior;
                }

                if (somaAtual > maiorLocal) {
                    maiorLocal = somaAtual;
                }
            }

            if (maiorLocal > maiorGlobal) {
                maiorGlobal = maiorLocal;
                indiceMaior = i;
            }
        }
        return new int[]{maiorGlobal, indiceMaior};
    }

    // Função para encontrar a maior soma contígua percorrendo as colunas
    public static int[] encontrarMaiorSomaContiguaColunas(int[][] matriz, int l, int c) {
        int maiorGlobal = -2147483648;
        int indiceMaior = 0;

        for (int j = 0; j < c; j++) {
            int maiorLocal = matriz[0][j];
            int somaAtual = matriz[0][j];

            for (int i = 1; i < l; i++) {
                int somaComAnterior = somaAtual + matriz[i][j];
                if (matriz[i][j] > somaComAnterior) {
                    somaAtual = matriz[i][j];
                } else {
                    somaAtual = somaComAnterior;
                }

                if (somaAtual > maiorLocal) {
                    maiorLocal = somaAtual;
                }
            }

            if (maiorLocal > maiorGlobal) {
                maiorGlobal = maiorLocal;
                indiceMaior = j;
            }
        }
        return new int[]{maiorGlobal, indiceMaior};
    }
}