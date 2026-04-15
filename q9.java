import java.util.Scanner;

public class q9 {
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

        // Chamada das funções
        int somaPrincipal = calcularDiagonalPrincipal(matriz, n);
        int somaSecundaria = calcularDiagonalSecundaria(matriz, n);
        int somaSemRepetirCentro = calcularSomaDiagonaisSemCentro(matriz, n, somaPrincipal, somaSecundaria);

        System.out.println();
        System.out.println("Soma da diagonal principal: " + somaPrincipal);
        System.out.println("Soma da diagonal secundaria: " + somaSecundaria);
        System.out.println("Soma total das diagonais sem repetir o centro: " + somaSemRepetirCentro);

        teclado.close();
    }

    // Função para somar a diagonal principal
    public static int calcularDiagonalPrincipal(int[][] matriz, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += matriz[i][i];
        }
        return soma;
    }

    // Função para somar a diagonal secundária
    public static int calcularDiagonalSecundaria(int[][] matriz, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += matriz[i][n - 1 - i];
        }
        return soma;
    }

    // Função para consolidar a soma sem repetir o elemento central em matrizes ímpares
    public static int calcularSomaDiagonaisSemCentro(int[][] matriz, int n, int principal, int secundaria) {
        int total = principal + secundaria;
        
        // Se a ordem for ímpar, subtraímos o elemento central que foi contado duas vezes
        if (n % 2 != 0) {
            int meio = n / 2;
            total -= matriz[meio][meio];
        }
        return total;
    }
}