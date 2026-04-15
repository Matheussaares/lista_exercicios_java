import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de dias (linhas) e turnos (colunas):");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matriz = new int[l][c];

        System.out.println("Digite os dados da matriz:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        System.out.println();
        
        // Chamada das funções para encontrar os índices
        int indiceLinhaMaior = encontrarLinhaMaiorSoma(matriz, l, c);
        int indiceColunaMaior = encontrarColunaMaiorSoma(matriz, l, c);

        System.out.println("Linha com maior soma: " + indiceLinhaMaior);
        System.out.println("Coluna com maior soma: " + indiceColunaMaior);

        teclado.close();
    }

    // Função para processar somas das linhas e retornar o índice da maior
    public static int encontrarLinhaMaiorSoma(int[][] matriz, int l, int c) {
        int maiorSoma = 0;
        int indiceMaior = 0;

        for (int i = 0; i < l; i++) {
            int somaLinha = 0;
            for (int j = 0; j < c; j++) {
                somaLinha += matriz[i][j];
            }
            System.out.println("Soma da linha " + i + ": " + somaLinha);

            if (i == 0 || somaLinha > maiorSoma) {
                maiorSoma = somaLinha;
                indiceMaior = i;
            }
        }
        return indiceMaior;
    }

    // Função para processar somas das colunas e retornar o índice da maior
    public static int encontrarColunaMaiorSoma(int[][] matriz, int l, int c) {
        int maiorSoma = 0;
        int indiceMaior = 0;

        for (int j = 0; j < c; j++) {
            int somaColuna = 0;
            for (int i = 0; i < l; i++) {
                somaColuna += matriz[i][j];
            }
            System.out.println("Soma da coluna " + j + ": " + somaColuna);

            if (j == 0 || somaColuna > maiorSoma) {
                maiorSoma = somaColuna;
                indiceMaior = j;
            }
        }
        return indiceMaior;
    }
}