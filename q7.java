import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de clientes (linhas) e contas por cliente (colunas):");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matriz = new int[l][c];

        System.out.println("Digite os valores da matriz:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        // Chamada da função para processar as somas e encontrar a maior
        processarSomasDeClientes(matriz, l, c);

        teclado.close();
    }

    // Função para calcular a soma de cada linha e identificar a maior soma total
    public static void processarSomasDeClientes(int[][] matriz, int linhas, int colunas) {
        int maiorSoma = 0;

        System.out.println();
        for (int i = 0; i < linhas; i++) {
            int somaLinha = 0;
            for (int j = 0; j < colunas; j++) {
                somaLinha += matriz[i][j];
            }

            System.out.println("Soma da linha " + i + ": " + somaLinha);

            // Lógica para identificar o maior valor
            if (i == 0 || somaLinha > maiorSoma) {
                maiorSoma = somaLinha;
            }
        }

        System.out.println("Maior soma: " + maiorSoma);
    }
}