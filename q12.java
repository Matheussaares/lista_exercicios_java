import java.util.Scanner;

public class q12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de linhas e colunas da matriz original:");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matrizOriginal = new int[l][c];

        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matrizOriginal[i][j] = teclado.nextInt();
            }
        }

        System.out.println("Digite as novas dimensoes (linhas e colunas):");
        int r = teclado.nextInt();
        int s = teclado.nextInt();

        // Chamada da função de validação e processamento
        if (!validarEReorganizar(matrizOriginal, l, c, r, s)) {
            System.out.println("\nReorganizacao impossivel");
        }

        teclado.close();
    }

    // Função que valida se o total de elementos é compatível e faz a reorganização
    public static boolean validarEReorganizar(int[][] matriz, int l, int c, int r, int s) {
        if ((l * c) != (r * s)) {
            return false;
        }

        // Primeiro, transformamos a matriz em um vetor (linearização)
        int[] temporario = linearizarMatriz(matriz, l, c);

        // Depois, exibimos com as novas dimensões
        System.out.println("\nMatriz reorganizada:");
        int k = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < s; j++) {
                System.out.print(temporario[k++] + " ");
            }
            System.out.println();
        }
        return true;
    }

    // Função simples auxiliar para transformar matriz em vetor
    public static int[] linearizarMatriz(int[][] matriz, int l, int c) {
        int[] vetor = new int[l * c];
        int k = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                vetor[k++] = matriz[i][j];
            }
        }
        return vetor;
    }
}