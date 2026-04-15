import java.util.Scanner;

public class q16 {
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

        // Vetores para armazenar os totais
        int[] saidas = new int[n];
        int[] chegadas = new int[n];

        // Chamada das funções
        calcularFluxos(matriz, saidas, chegadas, n);
        exibirFluxos(saidas, chegadas, n);
        
        int terminalMaiorDif = encontrarMaiorDiferenca(saidas, chegadas, n);
        boolean simetrica = verificarSimetria(matriz, n);

        System.out.println("Terminal com maior diferenca absoluta entre saidas e chegadas: " + terminalMaiorDif);
        System.out.println("Matriz simetrica: " + (simetrica ? "sim" : "nao"));

        teclado.close();
    }

    // Função para calcular o total de saídas (linhas) e chegadas (colunas)
    public static void calcularFluxos(int[][] matriz, int[] saidas, int[] chegadas, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                saidas[i] += matriz[i][j];
                chegadas[j] += matriz[i][j];
            }
        }
    }

    // Função apenas para exibir os resultados dos fluxos
    public static void exibirFluxos(int[] saidas, int[] chegadas, int n) {
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.println("Saidas do terminal " + i + ": " + saidas[i]);
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Chegadas no terminal " + i + ": " + chegadas[i]);
        }
    }

    // Função para encontrar o terminal com a maior diferença absoluta (módulo)
    public static int encontrarMaiorDiferenca(int[] saidas, int[] chegadas, int n) {
        int maiorDiferenca = -1;
        int terminalMaiorDif = 0;

        for (int i = 0; i < n; i++) {
            int diferenca = saidas[i] - chegadas[i];
            // Lógica manual para valor absoluto (sem Math.abs)
            if (diferenca < 0) {
                diferenca = -diferenca;
            }

            if (maiorDiferenca == -1 || diferenca > maiorDiferenca) {
                maiorDiferenca = diferenca;
                terminalMaiorDif = i;
            }
        }
        return terminalMaiorDif;
    }

    // Função para verificar se a matriz é simétrica (M[i][j] == M[j][i])
    public static boolean verificarSimetria(int[][] matriz, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }
}