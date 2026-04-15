import java.util.Scanner;

public class q18 {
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

        // Chamada da função principal de processamento
        processarPontosDePico(matriz, l, c);

        teclado.close();
    }

    // Função para verificar se uma posição específica é um ponto de pico
    public static boolean ehPontoDePico(int[][] matriz, int i, int j, int l, int c) {
        int valorAtual = matriz[i][j];

        // Verifica vizinho de cima
        if (i > 0 && valorAtual <= matriz[i - 1][j]) return false;
        // Verifica vizinho de baixo
        if (i < l - 1 && valorAtual <= matriz[i + 1][j]) return false;
        // Verifica vizinho da esquerda
        if (j > 0 && valorAtual <= matriz[i][j - 1]) return false;
        // Verifica vizinho da direita
        if (j < c - 1 && valorAtual <= matriz[i][j + 1]) return false;

        return true;
    }

    // Função para percorrer a matriz, contar picos e achar o maior deles
    public static void processarPontosDePico(int[][] matriz, int l, int c) {
        int quantidadePicos = 0;
        int maiorValorPico = -1;
        int linhaMaiorPico = 0;
        int colunaMaiorPico = 0;

        System.out.println();
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (ehPontoDePico(matriz, i, j, l, c)) {
                    quantidadePicos++;
                    
                    if (maiorValorPico == -1 || matriz[i][j] > maiorValorPico) {
                        maiorValorPico = matriz[i][j];
                        linhaMaiorPico = i;
                        colunaMaiorPico = j;
                    }
                }
            }
        }

        System.out.println("Quantidade de pontos de pico: " + quantidadePicos);
        System.out.println("Posicao do maior ponto de pico: " + linhaMaiorPico + " " + colunaMaiorPico);
        System.out.println("Valor do maior ponto de pico: " + maiorValorPico);
    }
}