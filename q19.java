import java.util.Scanner;

public class q19 {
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

        // A primeira linha serve como base de comparação
        int somaReferencia = calcularSomaLinha(matriz, 0, n);
        
        // Chamada da função que centraliza a verificação de todas as estruturas
        int estruturasDiferentes = verificarConsistencia(matriz, n, somaReferencia);

        System.out.println();
        if (estruturasDiferentes == 0) {
            System.out.println("Matriz consistente: sim");
            System.out.println("Valor comum das somas: " + somaReferencia);
        } else {
            System.out.println("Matriz consistente: nao");
            System.out.println("Quantidade de estruturas com soma diferente da primeira linha: " + estruturasDiferentes);
        }

        teclado.close();
    }

    // Função para calcular a soma de uma linha específica
    public static int calcularSomaLinha(int[][] matriz, int linha, int n) {
        int soma = 0;
        for (int j = 0; j < n; j++) {
            soma += matriz[linha][j];
        }
        return soma;
    }

    // Função para calcular a soma de uma coluna específica
    public static int calcularSomaColuna(int[][] matriz, int coluna, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += matriz[i][coluna];
        }
        return soma;
    }

    // Função que verifica linhas, colunas e diagonais em relação à referência
    public static int verificarConsistencia(int[][] matriz, int n, int ref) {
        int contador = 0;

        // Verifica todas as linhas
        for (int i = 0; i < n; i++) {
            if (calcularSomaLinha(matriz, i, n) != ref) {
                contador++;
            }
        }

        // Verifica todas as colunas
        for (int j = 0; j < n; j++) {
            if (calcularSomaColuna(matriz, j, n) != ref) {
                contador++;
            }
        }

        // Verifica Diagonais
        int somaPrincipal = 0;
        int somaSecundaria = 0;
        for (int i = 0; i < n; i++) {
            somaPrincipal += matriz[i][i];
            somaSecundaria += matriz[i][n - 1 - i];
        }

        if (somaPrincipal != ref) contador++;
        if (somaSecundaria != ref) contador++;

        return contador;
    }
}