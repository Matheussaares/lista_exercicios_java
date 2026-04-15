import java.util.Scanner;

public class q14 {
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

        // Chamada das funções para processar os dados
        int indiceLinhaMaior = encontrarLinhaMaiorSoma(matriz, l, c);
        int indiceColunaMenor = encontrarColunaMenorSoma(matriz, l, c);
        double mediaGeral = calcularMediaGeral(matriz, l, c);
        int acimaMedia = contarAcimaMedia(matriz, l, c, mediaGeral);

        System.out.println();
        System.out.println("Linha com maior soma: " + indiceLinhaMaior);
        System.out.println("Coluna com menor soma: " + indiceColunaMenor);
        System.out.printf("Media geral: %.2f\n", mediaGeral);
        System.out.println("Quantidade acima da media: " + acimaMedia);

        teclado.close();
    }

    // Função para identificar o índice da linha com a maior soma
    public static int encontrarLinhaMaiorSoma(int[][] matriz, int l, int c) {
        int maiorSoma = 0;
        int indiceMaior = 0;
        for (int i = 0; i < l; i++) {
            int somaLinha = 0;
            for (int j = 0; j < c; j++) {
                somaLinha += matriz[i][j];
            }
            if (i == 0 || somaLinha > maiorSoma) {
                maiorSoma = somaLinha;
                indiceMaior = i;
            }
        }
        return indiceMaior;
    }

    // Função para identificar o índice da coluna com a menor soma
    public static int encontrarColunaMenorSoma(int[][] matriz, int l, int c) {
        int menorSoma = 0;
        int indiceMenor = 0;
        for (int j = 0; j < c; j++) {
            int somaColuna = 0;
            for (int i = 0; i < l; i++) {
                somaColuna += matriz[i][j];
            }
            if (j == 0 || somaColuna < menorSoma) {
                menorSoma = somaColuna;
                indiceMenor = j;
            }
        }
        return indiceMenor;
    }

    // Função para calcular a média geral de todos os elementos
    public static double calcularMediaGeral(int[][] matriz, int l, int c) {
        double soma = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                soma += matriz[i][j];
            }
        }
        return soma / (l * c);
    }

    // Função para contar elementos acima de um valor de referência
    public static int contarAcimaMedia(int[][] matriz, int l, int c, double media) {
        int cont = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (matriz[i][j] > media) {
                    cont++;
                }
            }
        }
        return cont;
    }
}