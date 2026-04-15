import java.util.Scanner;

public class q11 {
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

        // Chamada da função para exibir a transposta
        exibirMatrizTransposta(matriz, l, c);

        teclado.close();
    }

    // Função que inverte a lógica de exibição para mostrar a transposta
    public static void exibirMatrizTransposta(int[][] matriz, int linhas, int colunas) {
        System.out.println("\nMatriz transposta:");
        for (int j = 0; j < colunas; j++) {
            for (int i = 0; i < linhas; i++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}